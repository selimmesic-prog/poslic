package com.poslic.navigation

/**
 * All navigation routes in the app.
 * Routes are organized by feature/flow.
 */
object Routes {
    // Auth
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val FORGOT_PASSWORD = "forgot_password"
    const val EMAIL_VERIFICATION = "email_verification/{email}"

    // Main (Bottom Navigation)
    const val MAIN = "main"
    const val HOME = "home"
    const val JOBS = "jobs"
    const val CREATE_JOB = "create_job"
    const val MESSAGES = "messages"
    const val PROFILE = "profile"

    // Jobs
    const val JOB_DETAILS = "job_details/{jobId}"
    const val JOB_MANAGEMENT = "job_management/{jobId}"
    const val EDIT_JOB = "edit_job/{jobId}"

    // Profile
    const val EDIT_PROFILE = "edit_profile"
    const val USER_PROFILE = "user_profile/{userId}"
    const val CHANGE_PASSWORD = "change_password"
    const val MY_INTERESTS = "my_interests"

    // Notifications
    const val NOTIFICATIONS = "notifications"

    // Helper functions for routes with arguments
    fun jobDetails(jobId: String) = "job_details/$jobId"
    fun jobManagement(jobId: String) = "job_management/$jobId"
    fun editJob(jobId: String) = "edit_job/$jobId"
    fun userProfile(userId: String) = "user_profile/$userId"
    fun emailVerification(email: String) = "email_verification/${java.net.URLEncoder.encode(email, "UTF-8")}"
}

/**
 * Navigation argument keys
 */
object NavArgs {
    const val JOB_ID = "jobId"
    const val USER_ID = "userId"
    const val EMAIL = "email"
}
