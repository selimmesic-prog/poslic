const functions = require("firebase-functions");
const admin = require("firebase-admin");

admin.initializeApp();

const db = admin.firestore();
const messaging = admin.messaging();

/**
 * Cloud Function triggered when a new message is created in a conversation.
 * Sends a push notification to the recipient.
 */
exports.onNewMessage = functions.firestore
    .document("conversations/{conversationId}/messages/{messageId}")
    .onCreate(async (snapshot, context) => {
      const {conversationId} = context.params;
      const message = snapshot.data();

      if (!message) {
        console.log("No message data");
        return null;
      }

      const senderId = message.senderId;
      const messageContent = message.content || "";
      const messageType = message.type || "TEXT";

      try {
        // Get the conversation to find participants
        const conversationDoc = await db
            .collection("conversations")
            .doc(conversationId)
            .get();

        if (!conversationDoc.exists) {
          console.log("Conversation not found:", conversationId);
          return null;
        }

        const conversation = conversationDoc.data();
        const participantIds = conversation.participantIds || [];
        const jobId = conversation.jobId || "";

        // Find the recipient (the participant who is not the sender)
        const recipientId = participantIds.find((id) => id !== senderId);

        if (!recipientId) {
          console.log("No recipient found");
          return null;
        }

        // Get sender's name for notification title
        const senderDoc = await db.collection("users").doc(senderId).get();
        const senderName = senderDoc.exists ?
            (senderDoc.data().displayName ||
             `${senderDoc.data().firstName} ${senderDoc.data().lastName}`) :
            "Someone";

        // Get recipient's FCM token
        const recipientDoc = await db.collection("users").doc(recipientId).get();

        if (!recipientDoc.exists) {
          console.log("Recipient not found:", recipientId);
          return null;
        }

        const recipientData = recipientDoc.data();
        const fcmToken = recipientData.fcmToken;

        if (!fcmToken) {
          console.log("No FCM token for recipient:", recipientId);
          return null;
        }

        // Prepare notification body based on message type
        let notificationBody = messageContent;
        if (messageType === "OFFER") {
          const offerAmount = message.offerAmount;
          notificationBody = offerAmount ?
              `Sent an offer: ${offerAmount} KM` :
              "Sent an offer";
        } else if (messageType === "SYSTEM") {
          notificationBody = messageContent || "System message";
        }

        // Truncate long messages
        if (notificationBody.length > 100) {
          notificationBody = notificationBody.substring(0, 97) + "...";
        }

        // Send FCM notification
        const fcmMessage = {
          token: fcmToken,
          notification: {
            title: senderName,
            body: notificationBody,
          },
          data: {
            conversationId: conversationId,
            jobId: jobId,
            otherUserId: senderId,
            type: "MESSAGE",
          },
          android: {
            priority: "high",
            notification: {
              channelId: "messages",
              priority: "high",
              defaultSound: true,
              defaultVibrateTimings: true,
            },
          },
        };

        const response = await messaging.send(fcmMessage);
        console.log("Notification sent successfully:", response);
        return response;
      } catch (error) {
        console.error("Error sending notification:", error);
        return null;
      }
    });
