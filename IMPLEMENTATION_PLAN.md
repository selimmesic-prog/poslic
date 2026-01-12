# Poslić Android - Implementation Plan

## Overview
Native Android app (Kotlin + Jetpack Compose) following MVI + Clean Architecture patterns.
- **MinSDK**: 29
- **Target**: Bosnia and Herzegovina gig economy marketplace

---

## Phase 1: Project Setup & Foundation

### 1.1 Project Configuration
- [ ] Create new Android project with Compose
- [ ] Configure build.gradle with dependencies:
  - Jetpack Compose + Material3
  - Koin (DI)
  - Firebase (Auth, Firestore, Storage)
  - Navigation Compose
  - Coroutines + Flow
  - Coil (image loading)
- [ ] Setup build flavors (dev, staging, production)
- [ ] Configure ktlint for code formatting
- [ ] Setup Firebase project and add google-services.json

### 1.2 Core Module Structure
```
app/src/main/java/com/poslic/
├── core/
│   ├── cache/
│   │   └── UserProfileCache.kt
│   ├── presentation/
│   │   └── BaseViewModel.kt
│   ├── di/
│   │   ├── AppModule.kt
│   │   └── FirebaseModule.kt
│   ├── data/
│   │   └── firebase/
│   │       └── FirestoreService.kt
│   ├── domain/
│   │   ├── model/
│   │   └── repository/
│   ├── ui/
│   │   ├── theme/
│   │   │   ├── Color.kt
│   │   │   ├── Type.kt
│   │   │   ├── Dimensions.kt
│   │   │   └── Theme.kt
│   │   └── components/
│   └── utils/
│       ├── ObserveAsEvents.kt
│       └── Extensions.kt
├── features/
└── navigation/
    ├── Routes.kt
    └── AppNavGraph.kt
```

### 1.3 Design System (core/ui)
- [ ] Define color palette (Primary: #10B981, Secondary: #3B82F6)
- [ ] Define typography
- [ ] Define spacing system (Spacing.kt)
- [ ] Create base components:
  - PoslicButton
  - PoslicTextField
  - PoslicCard
  - LoadingIndicator

### 1.4 Base Architecture Classes
- [ ] BaseViewModel with MVI pattern (State, Intent, Effect)
- [ ] BaseUseCase and BaseUseCaseParams
- [ ] ObserveAsEvents composable for lifecycle-aware effect collection
- [ ] Result wrapper for use cases

---

## Phase 2: Authentication Feature

### 2.1 Feature Structure
```
features/auth/
├── presentation/
│   ├── splash/
│   │   ├── SplashScreen.kt
│   │   ├── SplashViewModel.kt
│   │   └── contract/
│   │       ├── SplashState.kt
│   │       ├── SplashIntent.kt
│   │       └── SplashEffect.kt
│   ├── login/
│   │   ├── LoginScreen.kt
│   │   ├── LoginViewModel.kt
│   │   └── contract/
│   │       ├── LoginState.kt
│   │       ├── LoginIntent.kt
│   │       └── LoginEffect.kt
│   └── register/
│       ├── RegisterScreen.kt
│       ├── RegisterViewModel.kt
│       └── contract/
│           ├── RegisterState.kt
│           ├── RegisterIntent.kt
│           └── RegisterEffect.kt
├── domain/
│   ├── model/
│   │   └── User.kt
│   ├── repository/
│   │   └── AuthRepository.kt
│   └── usecase/
│       ├── LoginUseCase.kt
│       ├── RegisterUseCase.kt
│       ├── GetCurrentUserUseCase.kt
│       └── LogoutUseCase.kt
├── data/
│   ├── repository/
│   │   └── AuthRepositoryImpl.kt
│   └── remote/
│       └── dto/
│           └── UserDto.kt
└── di/
    └── AuthModule.kt
```

### 2.2 Screens to Implement
- [ ] **Splash Screen**: Logo, app name "Poslić", motto "Pronađi Radi Zaradi"
- [ ] **Login Screen**: Email, Password, Login button, Register link, Forgot password link
- [ ] **Register Screen**: First name, Last name, Email, Phone (+387 validation), Password, Confirm password

### 2.3 Business Logic
- [ ] Firebase Auth integration
- [ ] User document creation in Firestore on register
- [ ] Phone number validation (BiH format: +387)
- [ ] Password strength validation
- [ ] Session persistence check on splash

---

## Phase 3: Navigation & Main Shell

### 3.1 Navigation Setup
- [ ] Define Routes object with all app routes
- [ ] Create AuthNavGraph (splash, login, register)
- [ ] Create MainNavGraph (tabs + modal screens)
- [ ] Bottom navigation bar with 5 tabs:
  1. Home (Početna)
  2. Jobs (Poslovi)
  3. Create (+) - FAB style
  4. Messages (Poruke)
  5. Profile (Profil)

### 3.2 Main Shell Structure
```
navigation/
├── Routes.kt
├── AuthNavGraph.kt
├── MainNavGraph.kt
└── BottomNavBar.kt
```

---

## Phase 4: Profile Feature

### 4.1 Feature Structure
```
features/profile/
├── presentation/
│   ├── profile/
│   │   ├── ProfileScreen.kt
│   │   ├── ProfileViewModel.kt
│   │   ├── contract/
│   │   └── components/
│   │       ├── ProfileHeader.kt
│   │       ├── ProfileStats.kt
│   │       └── ReviewsSection.kt
│   ├── edit_profile/
│   │   ├── EditProfileScreen.kt
│   │   ├── EditProfileViewModel.kt
│   │   └── contract/
│   └── user_profile/
│       ├── UserProfileScreen.kt
│       ├── UserProfileViewModel.kt
│       └── contract/
├── domain/
│   ├── model/
│   │   ├── UserProfile.kt
│   │   └── Review.kt
│   ├── repository/
│   │   └── ProfileRepository.kt
│   └── usecase/
│       ├── GetUserProfileUseCase.kt
│       ├── UpdateProfileUseCase.kt
│       ├── UploadProfilePhotoUseCase.kt
│       └── GetUserReviewsUseCase.kt
├── data/
│   ├── repository/
│   │   └── ProfileRepositoryImpl.kt
│   └── remote/
│       └── dto/
└── di/
    └── ProfileModule.kt
```

### 4.2 Screens to Implement
- [ ] **My Profile (Private)**: Avatar upload, name, surname, phone, address, bio, change password, logout
- [ ] **User Profile (Public)**: Avatar, name, stats (jobs created/done), reviews tabs (As Worker/As Employer)
- [ ] **Edit Profile Screen**: Editable fields with validation

### 4.3 Business Logic
- [ ] Profile photo upload to Firebase Storage
- [ ] Contact privacy logic (phone/email hidden unless active/completed job exists)
- [ ] Separate ratings for client vs tasker roles
- [ ] BiH address handling

---

## Phase 5: Job Creation Feature

### 5.1 Feature Structure
```
features/create_job/
├── presentation/
│   ├── CreateJobScreen.kt
│   ├── CreateJobViewModel.kt
│   ├── contract/
│   │   ├── CreateJobState.kt
│   │   ├── CreateJobIntent.kt
│   │   └── CreateJobEffect.kt
│   └── components/
│       ├── CategorySelector.kt
│       ├── LocationPicker.kt
│       └── TimingSelector.kt
├── domain/
│   ├── model/
│   │   ├── Job.kt
│   │   ├── Category.kt
│   │   └── Location.kt
│   ├── repository/
│   │   └── JobRepository.kt
│   └── usecase/
│       └── CreateJobUseCase.kt
├── data/
│   ├── repository/
│   │   └── JobRepositoryImpl.kt
│   └── remote/
│       └── dto/
│           └── JobDto.kt
└── di/
    └── CreateJobModule.kt
```

### 5.2 Screen to Implement
- [ ] **Create Job Screen**: Title, Category selector (hierarchical), Description, Price (KM), Timing (One Day/Period/Flexible), Location (default from user profile), Requirements (optional)

### 5.3 Business Logic
- [ ] Category hierarchy (Main -> Subcategory)
- [ ] BiH location hierarchy (Federation/RS/Brčko -> Canton -> Municipality)
- [ ] Default location from user profile
- [ ] Job status: OPEN on creation

---

## Phase 6: Home Screen (Job Discovery)

### 6.1 Feature Structure
```
features/home/
├── presentation/
│   ├── HomeScreen.kt
│   ├── HomeViewModel.kt
│   ├── contract/
│   │   ├── HomeState.kt
│   │   ├── HomeIntent.kt
│   │   └── HomeEffect.kt
│   └── components/
│       ├── JobSwipeCard.kt
│       ├── FilterModal.kt
│       ├── EmptyJobsState.kt
│       └── EmployerMiniProfile.kt
├── domain/
│   ├── model/
│   │   └── JobFilter.kt
│   ├── repository/
│   │   └── JobDiscoveryRepository.kt
│   └── usecase/
│       ├── GetJobsUseCase.kt
│       ├── ApplyToJobUseCase.kt
│       └── SkipJobUseCase.kt
├── data/
│   ├── repository/
│   │   └── JobDiscoveryRepositoryImpl.kt
│   └── local/
│       └── SkippedJobsStore.kt
└── di/
    └── HomeModule.kt
```

### 6.2 Screen to Implement
- [ ] **Home Screen**: Header ("Zdravo, {Name}!"), Notification icon with badge, Filter button, Swipe card stack
- [ ] **Filter Modal**: Category dropdown, Location selector, Clear/Apply buttons
- [ ] **Job Card**: Category, Price, Title, Description preview, Location, Date, Employer mini-profile

### 6.3 Business Logic
- [ ] Swipe right = Apply (create application)
- [ ] Swipe left = Skip (track locally per session)
- [ ] "Reset Skipped Jobs" button
- [ ] Pagination (load 15 jobs at a time)
- [ ] Filter by category and location
- [ ] Exclude user's own jobs and already-applied jobs

---

## Phase 7: Job Details Screen

### 7.1 Feature Structure
```
features/job_details/
├── presentation/
│   ├── JobDetailsScreen.kt
│   ├── JobDetailsViewModel.kt
│   ├── contract/
│   └── components/
│       ├── JobStatusBadge.kt
│       └── EmployerSection.kt
├── domain/
│   └── usecase/
│       └── GetJobDetailsUseCase.kt
└── di/
    └── JobDetailsModule.kt
```

### 7.2 Screen to Implement
- [ ] **Job Details**: Status indicator, Price, Title, Full description, Location, Date, Employer section (clickable), Apply button

---

## Phase 8: Jobs Management (My Jobs Screen)

### 8.1 Feature Structure
```
features/my_jobs/
├── presentation/
│   ├── my_jobs/
│   │   ├── MyJobsScreen.kt (Hub with tabs)
│   │   └── ...
│   ├── my_applications/
│   │   ├── MyApplicationsScreen.kt
│   │   ├── MyApplicationsViewModel.kt
│   │   ├── contract/
│   │   └── components/
│   │       └── ApplicationCard.kt
│   └── my_listings/
│       ├── MyListingsScreen.kt
│       ├── MyListingsViewModel.kt
│       ├── contract/
│       └── components/
│           ├── JobListingCard.kt
│           ├── JobTimeline.kt
│           └── ApplicantsList.kt
├── domain/
│   ├── model/
│   │   └── Application.kt
│   ├── repository/
│   │   └── MyJobsRepository.kt
│   └── usecase/
│       ├── GetMyApplicationsUseCase.kt
│       ├── GetMyListingsUseCase.kt
│       └── GetJobApplicantsUseCase.kt
├── data/
│   └── repository/
│       └── MyJobsRepositoryImpl.kt
└── di/
    └── MyJobsModule.kt
```

### 8.2 Screens to Implement
- [ ] **My Jobs Hub**: Tab switch between "Moje prijave" and "Moji oglasi"
- [ ] **My Applications**: Filter (All/Pending/In Progress/Finished), Application cards with infinite scroll
- [ ] **My Listings**: Filter (All/Open/Assigned/Finished), Job cards, "+" button to create
- [ ] **Job Management (detail)**: Visual timeline (Posted → Worker Found → In Progress → Done), Applicants list

### 8.3 Business Logic
- [ ] Filter applications by status
- [ ] Filter listings by status
- [ ] Infinite scroll pagination (5 items per batch)
- [ ] Navigate to applicant profile

---

## Phase 9: Messaging Feature

### 9.1 Feature Structure
```
features/messaging/
├── presentation/
│   ├── chats/
│   │   ├── ChatsScreen.kt
│   │   ├── ChatsViewModel.kt
│   │   ├── contract/
│   │   └── components/
│   │       └── ChatListItem.kt
│   └── chat/
│       ├── ChatScreen.kt
│       ├── ChatViewModel.kt
│       ├── contract/
│       └── components/
│           ├── MessageBubble.kt
│           ├── OfferCard.kt
│           ├── SystemMessage.kt
│           └── ChatInput.kt
├── domain/
│   ├── model/
│   │   ├── Conversation.kt
│   │   └── Message.kt
│   ├── repository/
│   │   └── MessagingRepository.kt
│   └── usecase/
│       ├── GetConversationsUseCase.kt
│       ├── GetMessagesUseCase.kt
│       ├── SendMessageUseCase.kt
│       ├── SendOfferUseCase.kt
│       ├── AcceptOfferUseCase.kt
│       └── DeclineOfferUseCase.kt
├── data/
│   └── repository/
│       └── MessagingRepositoryImpl.kt
└── di/
    └── MessagingModule.kt
```

### 9.2 Screens to Implement
- [ ] **Chats List**: Tabs (Active/Archived), Conversation list items
- [ ] **Chat Screen**: Message bubbles, Offer cards (with Accept/Decline), System messages, Input field, "Send Offer" button (for employer)

### 9.3 Business Logic
- [ ] Real-time messages with Firestore listeners
- [ ] Conversation identified by jobId + otherUserId
- [ ] Messages visible immediately (no acceptance needed)
- [ ] Archive conversations when job completed/paid or application rejected
- [ ] Archived = read-only

---

## Phase 10: Hiring Flow (The "Handshake")

### 10.1 Integrate into Messaging Feature
- [ ] **Send Offer**: Employer inputs agreed price, sends offer message
- [ ] **Offer Card UI**: Shows price, Accept/Decline buttons for worker
- [ ] **Accept Flow**:
  - Update job status to IN_PROGRESS
  - Set job.assignedTo = worker
  - Auto-reject other applicants
  - Unlock phone numbers (privacy)
  - Send notifications

### 10.2 Additional Use Cases
```
domain/usecase/
├── AcceptOfferUseCase.kt      # Handles full accept flow
├── DeclineOfferUseCase.kt
└── AutoRejectApplicantsUseCase.kt
```

---

## Phase 11: Job Completion & Reviews

### 11.1 Feature Structure
```
features/reviews/
├── presentation/
│   ├── ReviewModal.kt
│   ├── ReviewViewModel.kt
│   └── contract/
├── domain/
│   ├── model/
│   │   └── Review.kt
│   └── usecase/
│       ├── MarkJobFinishedUseCase.kt
│       ├── SubmitReviewUseCase.kt
│       └── GetPendingReviewsUseCase.kt
├── data/
│   └── repository/
│       └── ReviewRepositoryImpl.kt
└── di/
    └── ReviewModule.kt
```

### 11.2 Flow to Implement
- [ ] "Mark as Finished" button in chat
- [ ] Mandatory review modal (1-5 stars + comment)
- [ ] Two-phase completion:
  - First party reviews → job status = `pending_completion`
  - Second party reviews → job status = `completed`
- [ ] Update user ratings (clientRating / taskerRating)
- [ ] Archive conversation after both reviews

---

## Phase 12: Notifications Feature

### 12.1 Feature Structure
```
features/notifications/
├── presentation/
│   ├── NotificationsScreen.kt
│   ├── NotificationsViewModel.kt
│   ├── contract/
│   └── components/
│       └── NotificationItem.kt
├── domain/
│   ├── model/
│   │   └── Notification.kt
│   ├── repository/
│   │   └── NotificationsRepository.kt
│   └── usecase/
│       ├── GetNotificationsUseCase.kt
│       ├── MarkAllReadUseCase.kt
│       ├── DeleteNotificationUseCase.kt
│       └── DeleteAllNotificationsUseCase.kt
├── data/
│   └── repository/
│       └── NotificationsRepositoryImpl.kt
└── di/
    └── NotificationsModule.kt
```

### 12.2 Screen to Implement
- [ ] **Notifications Screen**: Header with "Delete All" and "Mark All Read", Notification list, Swipe-to-delete

### 12.3 Notification Types
- application (new applicant)
- application_accepted
- application_rejected
- offer_received
- offer_accepted
- offer_declined
- job_completed
- rating_pending
- message

---

## Phase 13: Polish & Testing

### 13.1 UI Polish
- [ ] Loading states for all screens
- [ ] Error handling with user-friendly messages
- [ ] Empty states with appropriate illustrations
- [ ] Pull-to-refresh where applicable
- [ ] Animations and transitions

### 13.2 Testing
- [ ] Unit tests for all ViewModels
- [ ] Unit tests for all Use Cases
- [ ] Repository tests with mocked Firestore
- [ ] UI tests for critical flows (auth, hiring)

### 13.3 Localization
- [ ] All strings in Bosnian (strings.xml)
- [ ] Date/time formatting for BiH locale

---

## Implementation Order Summary

| Phase | Feature | Priority | Dependencies |
|-------|---------|----------|--------------|
| 1 | Project Setup | Critical | None |
| 2 | Authentication | Critical | Phase 1 |
| 3 | Navigation Shell | Critical | Phase 2 |
| 4 | Profile | High | Phase 3 |
| 5 | Job Creation | High | Phase 3 |
| 6 | Home (Discovery) | High | Phase 5 |
| 7 | Job Details | High | Phase 6 |
| 8 | Jobs Management | High | Phase 5, 7 |
| 9 | Messaging | High | Phase 8 |
| 10 | Hiring Flow | Critical | Phase 9 |
| 11 | Reviews | High | Phase 10 |
| 12 | Notifications | Medium | Phase 3 |
| 13 | Polish & Testing | High | All |

---

## Caching Architecture

### In-Memory Cache (UserProfileCache)
Located at `core/cache/UserProfileCache.kt`, provides session-level caching for user profile data to reduce Firestore queries.

**Features:**
- 5-minute TTL (configurable)
- Thread-safe with `@Volatile` annotations
- Automatic invalidation on profile updates

**Cache Flow:**
```
1. Request user profile
2. Check cache (userId + TTL)
   ├── Cache HIT → Return cached data
   └── Cache MISS → Fetch from Firestore → Store in cache → Return
3. On profile update → Invalidate cache
4. On logout → Clear all cached data
```

**Integration Points:**
- `ProfileRepositoryImpl` - Populates cache on `getCurrentUserProfile()`, invalidates on updates
- `CreateJobRepositoryImpl` - Uses cached profile when creating jobs
- `LogoutUseCase` - Clears cache on logout

**DI Registration:**
```kotlin
// AppModule.kt
singleOf(::UserProfileCache)
```

---

## Firestore Collections Reference

```
users/{uid}
jobs/{jobId}
applications/{applicationId}
messages/{jobId}/messages/{messageId}
notifications/{notificationId}
reviews/{reviewId}
```

---

## Next Steps

1. Start with Phase 1: Create project, setup dependencies
2. Implement core architecture (BaseViewModel, theme, components)
3. Build authentication flow
4. Proceed feature by feature following the plan
