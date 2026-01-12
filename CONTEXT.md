# Poslić - TaskMatch Mobile App

## 1. App Overview
**Name:** Poslić
**Motto:** "Pronađi Radi Zaradi" (Find, Work, Earn)
**Type:** Gig Economy Marketplace (Jobs & Workers finder)
**Platform:** Mobile (React Native)
**Target Region:** Bosnia and Herzegovina (BiH)
**Core Concept:** A dual-role application where a single user account acts as both an Employer (posting jobs) and a Worker (finding jobs).

---

## 2. Requirements Specification

### Authentication Flow
* **Splash Screen:** App Logo, Name "Poslić", Motto.
* **Login Screen:**
    * Logo & Name centered at top.
    * Inputs: Email, Password.
    * Buttons: "Log In", "Don't have an account? Register" (Link), "Forgot Password?" (Link).
    * *Logic:* On success -> Home. On fail -> Error message.
* **Register Screen:**
    * Header: "Kreirajte novi račun".
    * Inputs: First Name, Last Name, Email, Phone (BiH validation required, e.g., +387), Password (strong), Confirm Password.
    * *Logic:* All fields mandatory. Email uniqueness check.
    * Footer: "Already have an account? Log In".

### Navigation (Bottom Tab Bar)
The app has 5 main tabs:
1.  **Home (Početna)** - Job Discovery.
2.  **Jobs (Poslovi)** - Management of applications and ads.
3.  **Create (Objavi)** - Quick access to job creation.
4.  **Messages (Poruke)** - Chat & Hiring negotiations.
5.  **Profile (Profil)** - User settings & Stats.

### A. Home Screen (Discovery)
* **Header:**
    * Left: "Zdravo, {Name}!" / "Pronađite posao koji vam odgovara".
    * Right: Notification Icon (with unread badge).
* **Filters (Modal):**
    * *Category:* Hierarchical Dropdown (Main Category -> Subcategory).
    * *Location:* Hierarchical selection specific to BiH (Federation/RS/Brčko -> Canton/Region -> Municipality).
    * *Actions:* "Clear Filters", "Show Results".
* **Job Cards (Swipe Interface):**
    * **UI:** Card stack. Displays Category, Price, Title, Description, Location, Date, Employer Mini-profile (Img, Name, Rating).
    * **Actions:**
        * Swipe Right: Apply (sends request).
        * Swipe Left: Skip (hides job, saves to "Skipped" list).
    * **Empty State:** "Trenutno nema dostupnih poslova". Button "Reset Skipped Jobs" allows re-viewing previously skipped cards.
* **Job Details (Screen/Modal):**
    * Status Indicator (Open, In Progress, Closed).
    * Price, Title, Full Description, Location, Date.
    * **Employer Section:** Clickable profile preview.
    * **Action:** "Apliciraj za posao" (Apply) button (if not already applied).

### B. Notifications Screen
* **Header:** "Obavještenja".
* **Actions:** "Obriši sve" (Delete All), "Označi kao pročitano" (Mark all read).
* **List Item:** Swipe left to delete single. Tap to view Job Details/Chat.

### C. Jobs Screen (Poslovi)
* **Header:** "Poslovi" - "Upravljajte svojim prijavama i oglasima".
* **Sub-navigation (Tabs/Buttons):**
    1.  **My Applications (Moje prijave)** - Worker View.
    2.  **My Ads (Moji oglasi)** - Employer View.

#### C1. My Applications
* **Filters:** All, Pending, In Progress, Finished.
* **List:** Infinite scroll (batches of 5).
* **Card UI:** Category vs Status, Title, Description, "Interested" label, Price, Location, Date.
* **Action:** "Pogledaj profil poslodavca".

#### C2. My Ads
* **Header:** "Moji oglasi", Back button, "+" (Create Job) button.
* **Filters:** All, Open, Assigned, Finished.
* **Create Job Flow (+):**
    * Fields: Title*, Category* (Selector), Description*, Price (KM)*, Timing (One Day/Period/Flexible), Location* (Default user address, editable), Requirements.
    * Buttons: "Cancel", "Create Job".
* **Job Management (My Ad Details):**
    * **Visual Timeline:** Posted -> Worker Found -> In Progress -> Done.
    * **Progress Bar:** % completion.
    * **Applicants Section:** List of applied users. Tap to view User Profile.

### D. User Profile (Public View)
* **Header:** "Profil", Back arrow.
* **Info:** Avatar (or dummy), Name.
* **Stats:** Jobs Created | Jobs Done.
* **Contact Privacy Logic:**
    * *Default:* Email and Phone are **HIDDEN/MASKED**.
    * *Visible:* Only visible if there is an Active ("In Progress") or Completed job contract between the viewer and the profile owner.
* **Reviews (Tab Switch):**
    * "As Worker" vs "As Employer".
    * Displays Average Rating & List of comments.

### E. User Profile (Private/Settings)
* **Editable Fields:**
    * Profile Picture (Upload).
    * Personal Info: Name, Surname.
    * Contact: Phone Number (BiH format), Address (used as default for new jobs).
    * Bio: Short description.
* **Account Settings:** Change Password, Logout.

### F. Messaging & Hiring Flow (The "Handshake")
* **Structure:** Tabs for "Active" and "Archived".
* **Chat Interface:** Standard messaging.
* **Message Visibility (Important):**
    * Messages are visible **immediately** to both parties, even before application acceptance.
    * When a worker applies to a job, both the worker and employer can chat right away.
    * Each conversation is identified by `jobId + otherUserId` to support multiple applicants per job.
* **Conversation Archiving:**
    * Conversations move to "Archived" tab when:
        * Job status becomes `completed` or `paid`, OR
        * Application status is `rejected`
    * Archived conversations are read-only (messaging disabled).
* **Hiring Process (Crucial Logic):**
    1.  **Offer:** Employer selects an applicant in chat and clicks **"Send Offer"** (Inputs agreed price if different from original).
    2.  **Decision:** Worker sees a system message card: "Offer received: {Price} KM". Buttons: **"Accept"** / **"Decline"**.
    3.  **On Accept:**
        * Job Status updates to `IN_PROGRESS`.
        * **Auto-Reject:** All other applicants for this job receive a notification: "Job filled by another candidate". Their application status changes to `REJECTED`.
        * **Privacy Unlock:** Phone numbers become visible to both parties.
* **Job Completion & Review (Two-Phase):**
    1.  Either Employer or Worker clicks **"Mark as Finished"**.
    2.  **Mandatory Review:** A modal opens immediately requiring a Star Rating (1-5) and a Comment.
    3.  **Status Flow:**
        * First party reviews → Job status becomes `pending_completion`
        * Second party reviews → Job status becomes `completed` or `paid`
    4.  **Both parties MUST review:** Each party sees the review button until they submit their review.
    5.  After reviewing, user sees status badge showing if waiting for other party's review.
    6.  Chat moves to "Archived" only when job is fully `completed` or `paid`.

### Data Models
* **User:** ID, Name, Email, Phone, HashedPassword, RatingWorker, RatingEmployer, Bio, Address.
* **Job:** ID, EmployerID, WorkerID (nullable), Status (OPEN, IN_PROGRESS, FINISHED), CategoryID, Location, Price, Description.
* **Application:** ID, JobID, WorkerID, Status (PENDING, REJECTED, ACCEPTED).
* **ChatMessage:** ID, SenderID, ReceiverID, JobID, Content, Type (TEXT, SYSTEM_OFFER, SYSTEM_ALERT).
* **Review:** ID, ReviewerID, TargetUserID, JobID, Role, Rating, Comment.

---

## 3. Tech Stack

### Core
- **React Native** (0.83.1) - Cross-platform mobile framework
- **TypeScript** - Type-safe JavaScript
- **React Navigation** - Navigation (Stack + Bottom Tabs)
- **Firebase** - Backend services
- **Java 17** - Required for Android builds (Java 18+ causes CMake/NDK failures)
- **Node.js 20+** - JavaScript runtime

### Firebase Services
- **Firebase Auth** - User authentication (email/password)
- **Firestore** - NoSQL database
- **Firebase Storage** - File storage (profile photos)
- **Firebase Admin SDK** - Server-side operations (in scripts)

### Key Libraries
- `react-native-safe-area-context` - Safe area handling
- `react-native-gesture-handler` - Gesture support (swipe-to-delete)
- `react-native-bootsplash` - Splash screen
- `react-native-vector-icons` (Ionicons) - Icons
- `react-native-image-picker` - Camera/gallery access
- `react-native-image-crop-picker` - Image cropping
- `react-native-maps` - Google Maps integration
- `@react-native-picker/picker` - Native picker component
- `@react-native-community/geolocation` - Location services
- `rn-swiper-list` - Tinder-style swipe cards
- `react-native-reanimated` - Animations

---

## 4. Application Architecture

### Navigation Structure
```
AppNavigator
├── AuthNavigator (Stack)
│   ├── LoginScreen
│   └── SignupScreen
└── MainNavigator (Stack)
    ├── MainTabs (Bottom Tabs)
    │   ├── HomeScreen (Job feed with swipe cards)
    │   ├── MyJobsScreen (Hub for jobs/applications)
    │   ├── Create (Opens CreateJob modal)
    │   ├── ChatsScreen (Messaging)
    │   └── ProfileScreen (User profile)
    └── Modal Screens
        ├── JobDetailsScreen
        ├── CreateJobScreen
        ├── EditProfileScreen
        ├── MyApplicationsScreen (Jobs applied to)
        ├── MyJobListingsScreen (Jobs created)
        ├── ChatScreen (Individual chat)
        ├── NotificationsScreen
        └── UserProfileScreen (View other users)
```

### Context Providers
- `AuthContext` - User authentication state and current user data
- `ToastContext` - Toast notifications (success/error/info)

### Database Collections (Firestore)

#### users
```typescript
{
  uid: string
  email: string
  displayName: string
  phone: string
  bio?: string
  skills?: string[]
  location?: { address: string, lat: number, lng: number }
  clientRating?: number // Rating as job creator
  taskerRating?: number // Rating as worker
  clientReviewCount?: number
  taskerReviewCount?: number
  jobsCreated?: number
  completedJobs?: number
  photoURL?: string
  emailVerified: boolean
  phoneVerified?: boolean
  createdAt: Date
}
```

#### jobs
```typescript
{
  id: string
  clientId: string
  clientName: string
  clientRating?: number
  title: string
  description: string
  category: string
  price: number
  location: string | { address: string, lat: number, lng: number }
  date?: string
  duration?: string
  requirements?: string
  status: 'open' | 'assigned' | 'in_progress' | 'completed' | 'paid'
  assignedTo?: string
  urgency?: 'today' | 'this_week' | 'flexible'
  createdAt: Date
}
```

#### applications
```typescript
{
  id: string
  jobId: string
  taskerId: string
  taskerName: string
  message: string
  status: 'pending' | 'accepted' | 'rejected'
  clientAccepted: boolean
  taskerAccepted: boolean
  createdAt: Date
}
```

#### messages
```typescript
{
  id: string
  jobId: string
  senderId: string
  message: string
  type: 'text' | 'system_offer' | 'system_alert'
  offerPrice?: number
  offerStatus?: 'pending' | 'accepted' | 'declined'
  createdAt: Date
  read: boolean
}
```

#### notifications
```typescript
{
  id: string
  userId: string
  type: 'application' | 'job_completed' | 'rating_pending' | 'message' | 'application_accepted' | 'application_rejected' | 'offer_received' | 'offer_accepted' | 'offer_declined'
  message: string
  read: boolean
  data?: { jobId?: string, senderId?: string, [key: string]: any }
  createdAt: Date
}
```

#### reviews
```typescript
{
  id: string
  revieweeId: string
  reviewerId: string
  reviewerName: string
  jobId: string
  jobTitle: string
  rating: number
  comment: string
  role: 'client' | 'tasker'
  createdAt: Date
}
```

---

## 5. File Structure

```
src/
├── assets/
│   └── animations/        # Lottie animations
├── components/
│   ├── JobCardContent.tsx # Swipe card content
│   ├── LoadingSpinner.tsx # Reusable loader
│   └── ...
├── constants/
│   └── categories.ts      # Job categories
├── context/
│   ├── AuthContext.tsx
│   └── ToastContext.tsx
├── navigation/
│   ├── AppNavigator.tsx
│   ├── AuthNavigator.tsx
│   └── MainNavigator.tsx
├── screens/
│   ├── Auth/
│   │   ├── LoginScreen.tsx
│   │   └── SignupScreen.tsx
│   └── Main/
│       ├── HomeScreen.tsx
│       ├── MyJobsScreen.tsx
│       ├── MyApplicationsScreen.tsx
│       ├── MyJobListingsScreen.tsx
│       ├── ChatsScreen.tsx
│       ├── ChatScreen.tsx
│       ├── ProfileScreen.tsx
│       ├── EditProfileScreen.tsx
│       ├── UserProfileScreen.tsx
│       ├── JobDetailsScreen.tsx
│       ├── CreateJobScreen.tsx
│       └── NotificationsScreen.tsx
├── services/
│   └── firebase/
│       ├── index.ts
│       └── firestore.ts
├── theme/
│   └── index.ts
├── types/
│   └── index.ts
└── App.tsx
```

---

## 6. Theme

- **Primary color:** `#10B981` (Green)
- **Secondary color:** `#3B82F6` (Blue)
- **Background:** `#F5F5F5`
- **Card:** `#FFFFFF`
- **Text:** `#1F2937`
- **Border radius:** 12px (standard), 8px (small)

---

## 7. Key Implementation Notes

### Swipe Cards (HomeScreen)
- Uses `rn-swiper-list` library
- Pagination: loads 15 jobs at a time
- Right swipe = Apply (fire-and-forget)
- Left swipe = Skip (session-tracked)
- "Vrati preskočene oglase" button to restore skipped jobs
- Total job count shown in filter bar (excludes applied jobs)

### Dual Role System
- Every user can both post jobs AND apply to jobs
- No separate "userType" restriction
- Ratings tracked separately for client and tasker roles

### Contact Privacy
- Phone/Email hidden by default on public profiles
- Only visible when there's an active or completed job between users

### Hiring "Handshake" Flow
1. Worker applies to job
2. Employer sends offer (can adjust price)
3. Worker accepts/declines offer
4. On accept: job becomes IN_PROGRESS, other applicants auto-rejected
5. Either party can mark job finished
6. Mandatory review after completion

---

## 8. BiH-Specific Requirements

- Phone validation: +387 format
- Location hierarchy: Federation/RS/Brčko -> Canton/Region -> Municipality
- All UI text in Bosnian language
- Currency: KM (Convertible Mark)
- Cities list includes major BiH cities

---

## 9. Notes for Development

1. **Java 17 is required** - Java 18+ will fail with CMake/NDK "restricted method" errors
2. Always use TypeScript types from `src/types/index.ts`
3. Follow existing Firestore patterns in `src/services/firebase/firestore.ts`
4. Use theme values from `src/theme/index.ts`
5. Handle errors with toast notifications
6. Firestore doesn't accept `undefined` - use conditional field inclusion
7. Clean up listeners in useEffect cleanup functions
8. UI text should be in Bosnian

---

## 10. Architecture & Coding Guidelines

**MVI (Model-View-Intent) + Clean Architecture** - Reference `add_new_access_screen` and `profile_screen` as examples of fully migrated features.

**Naming**: Do NOT use `V2` suffix unless absolutely necessary (e.g., name conflict with existing screen).

**Feature Independence**: Features must NOT depend on each other. Each feature owns its complete data/domain/presentation layers including repositories. Only truly shared logic goes to `core/` packages:
- `core/domain/usecase/` - Shared use cases (auth, user, property)
- `core/domain/repository/` - Shared repository interfaces (AuthRepository, UserRepository, PropertyRepository)
- `core/domain/model/` - Shared domain models
- `core/data/repository/` - Shared repository implementations
- `core/di/` - Core DI modules (GlobalModule, NetworkModule, DatabaseModule, ViewModelModule)

### Layer Structure

Each feature (and sub-feature) follows this pattern with its **own** data/domain/presentation layers:
```
features/{feature}/
├── presentation/
│   ├── {Feature}ViewModel.kt      # Extends BaseViewModel<State, Intent, Effect>
│   ├── {Feature}Screen.kt         # Composable UI
│   ├── contract/
│   │   ├── {Feature}State.kt      # Data class for UI state
│   │   ├── {Feature}Intent.kt     # Sealed interface for user actions
│   │   └── {Feature}Effect.kt     # Sealed interface for one-off side effects
│   ├── components/                # Feature-specific composables
│   ├── model/                     # Presentation-layer models (e.g., ActionItemType, enums)
│   └── utils/
│       └── {Feature}Constants.kt  # Log messages, format patterns, tab names
├── domain/
│   ├── usecase/                   # Business logic use cases
│   ├── model/                     # Domain models
│   └── repository/                # Repository interfaces
├── data/
│   ├── repository/                # Repository implementations
│   ├── local/                     # Room DAOs, entities, mappers
│   └── remote/                    # API services, DTOs
└── di/
    └── {Feature}Module.kt         # Koin DI module
```

**Sub-features**: Each sub-feature has its own complete layer structure. For example:
```
features/add_new_access_screen/
├── main/                          # Parent feature
│   ├── presentation/
│   ├── domain/
│   ├── data/
│   └── di/
├── access_schedule/               # Sub-feature with own layers
│   ├── presentation/
│   ├── domain/
│   └── data/
├── add_guest_details/             # Sub-feature with own layers
│   ├── presentation/
│   ├── domain/
│   └── data/
└── guest_invite_policy/           # Sub-feature with own layers
    ├── presentation/
    ├── domain/
    └── data/
```

### MVI Contracts

**State** (`contract/{Feature}State.kt`):
```kotlin
data class ProfileScreenState(
    val user: UserV2? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
)
```

**CRITICAL - State must NEVER contain:**
- DTOs (classes with `@SerializedName`, response bodies from API)
- Data layer models
- One-time events (use Effects instead)

**Example - DO NOT:**
```kotlin
data class MyScreenState(
    val response: ApiResponseDto? = null,  // ❌ DTO in State
)
```

**Example - DO:**
```kotlin
// Use Effect for one-time navigation/events triggered by API response
sealed interface MyScreenEffect {
    data class NavigateToSuccess(val id: String) : MyScreenEffect  // ✅
}
```

**Intent** (`contract/{Feature}Intent.kt`):
```kotlin
sealed interface ProfileScreenIntent {
    data class OnPropertySelected(val property: String) : ProfileScreenIntent
    data object OnRefresh : ProfileScreenIntent
}
```

**Effect** (`contract/{Feature}Effect.kt`):
```kotlin
sealed interface ProfileScreenEffect {
    data class NavigateToScreen(val route: String) : ProfileScreenEffect
    data object SignOut : ProfileScreenEffect
}
```

### ViewModel Pattern

**MANDATORY**: All ViewModels must extend `BaseViewModel<State, Intent, Effect>` from `core/presentation/BaseViewModel.kt`.

```kotlin
class ProfileViewModel(...) : BaseViewModel<ProfileScreenState, ProfileScreenIntent, ProfileScreenEffect>(
    ProfileScreenState()
) {
    override fun onIntent(intent: ProfileScreenIntent) {
        when (intent) {
            is ProfileScreenIntent.OnPropertySelected -> handlePropertySelected(intent.property)
        }
    }
}
```

- `setState { copy(...) }` - Update state immutably
- `setEffect { Effect.SomeEffect }` - Emit one-off side effects
- **No hardcoded strings** - Use constants from `presentation/utils/{Feature}Constants.kt`

### Use Case Pattern

**MANDATORY**: All Use Cases must extend one of the base classes from `core/domain/usecase/`.

**Clean Architecture Rules for Use Cases**:
- **NEVER inject services (Retrofit interfaces) directly into Use Cases** - Use Cases must only depend on repository interfaces
- Use Cases should only contain business logic (validation, orchestration)
- Data mapping, API calls, and response handling belong in the repository layer
- Use domain models in `Params`, not DTOs or primitive field lists

**Without params** - extend `BaseUseCase<R>`:
```kotlin
class FetchProfileDataUseCase(...) : BaseUseCase<ProfileDataModel>() {
    override suspend fun execute(): ProfileDataModel { ... }
}
```

**With params** - extend `BaseUseCaseParams<P, R>` with inner `Params` class:
```kotlin
class AddAccessScheduleUseCase(...) : BaseUseCaseParams<AddAccessScheduleUseCase.Params, Unit>() {
    override suspend fun execute(params: Params) { ... }

    data class Params(val accessSchedule: AccessSchedule)
}
```

**Example - DO NOT (service in Use Case):**
```kotlin
class InviteGuestUseCase(
    private val guestService: GuestService,  // ❌ Service directly in UseCase
) : BaseUseCaseParams<...>() { ... }
```

**Example - DO (repository abstraction):**
```kotlin
class InviteGuestUseCase(
    private val repository: AddGuestDetailsRepository,  // ✅ Repository interface
) : BaseUseCaseParams<...>() { ... }
```

Available base classes:
- `BaseUseCase<R>` - No input params, returns `Result<R>`
- `BaseUseCaseParams<P, R>` - With input params, returns `Result<R>`
- `BaseFlowUseCase` - For Flow-based use cases

### One Class Per File Rule

**MANDATORY**: Each DTO, model, and data class MUST be in its own file. Never couple multiple DTOs or data classes in the same file.

**Example - DO NOT:**
```kotlin
// ❌ Multiple DTOs in one file
// UserDto.kt
data class UserDto(...)
data class LocationDto(...)  // Should be in separate file
```

**Example - DO:**
```kotlin
// ✅ UserDto.kt - only contains UserDto
data class UserDto(...)

// ✅ LocationDto.kt - separate file for LocationDto
data class LocationDto(...)
```

This applies to:
- DTOs (`data/remote/dto/`)
- Domain models (`domain/model/`)
- Entities (`data/local/entity/`)
- Presentation models (`presentation/model/`)

### Service Pattern

**Each sub-feature should have its own service interface** with only the API endpoints it uses:

```
features/{feature}/{sub_feature}/
└── data/
    └── remote/
        ├── {SubFeature}Service.kt        # Retrofit interface
        └── dto/
            └── {SubFeature}Dto.kt        # Request/Response DTOs
```

**Example:**
```kotlin
// add_guest_details/data/remote/AddGuestDetailsService.kt
interface AddGuestDetailsService {
    @POST("users/me/orgs/{orgId}/properties/{propertyId}/guests/invite")
    suspend fun inviteGuest(
        @Path("orgId") orgId: String,
        @Path("propertyId") propertyId: String,
        @Body request: GuestInviteRequestDto,
    ): Response<Unit>
}
```

**DTOs** belong in `data/remote/dto/` and must NEVER leak beyond the data layer:
- Map DTOs to domain models in the repository implementation
- NEVER pass DTOs to Use Cases, ViewModels, State, or Components
- NEVER store DTOs in MVI State (use Effects for one-time events instead)

### Constants Pattern

**MANDATORY**: Each layer has its **own** constants file for proper separation of concerns. Never hardcode strings for field names, collection names, API keys, or log messages.

```
features/{feature}/
├── presentation/
│   └── utils/
│       └── {Feature}PresentationConstants.kt  # UI strings, format patterns
├── domain/
│   └── {Feature}DomainConstants.kt            # Business logic constants
└── data/
    └── {Feature}DataConstants.kt              # API keys, DB table names, field names
```

**Presentation constants** - Log messages, tab names, format patterns:
```kotlin
object ProfileScreenConstants {
    const val FAILED_TO_SIGN_OUT = "Failed to sign out on profile screen."
    const val DATE_FORMAT_PATTERN = "MMM d, yyyy"
}
```

**Data constants** - API/DB related, Firestore field names:
```kotlin
object AuthDataConstants {
    // Collection names
    const val COLLECTION_USERS = "users"

    // Field names (use in @PropertyName annotations and queries)
    const val FIELD_UID = "uid"
    const val FIELD_EMAIL = "email"
    const val FIELD_DISPLAY_NAME = "displayName"
}
```

**Example - DO NOT:**
```kotlin
// ❌ Hardcoded field names in DTO
@get:PropertyName("displayName")
var displayName: String = ""

// ❌ Hardcoded collection name in repository
firestore.collection("users")
```

**Example - DO:**
```kotlin
// ✅ Using constants for field names
@get:PropertyName(AuthDataConstants.FIELD_DISPLAY_NAME)
var displayName: String = ""

// ✅ Using constants for collection names
firestore.collection(AuthDataConstants.COLLECTION_USERS)
```

### String Resources (MANDATORY)

**NEVER hardcode user-visible strings.** All UI text must be externalized to `res/values/strings.xml`.

**Where strings belong:**
- `res/values/strings.xml` - All user-visible text (labels, messages, errors, placeholders)
- `presentation/utils/{Feature}Constants.kt` - Log messages, format patterns (non-user-visible)
- `data/{Feature}DataConstants.kt` - API keys, DB field names, collection names

**Pattern for Validation/Auth Errors:**
```kotlin
// 1. Define typed error sealed class with @StringRes
sealed class ValidationError(@StringRes val messageResId: Int) {
    data object EmailRequired : ValidationError(R.string.error_email_required)
    data object EmailInvalid : ValidationError(R.string.error_email_invalid)
    data object PasswordTooShort : ValidationError(R.string.error_password_too_short)
}

// 2. Use in State (NOT String)
data class LoginState(
    val emailError: ValidationError? = null,  // ✅ Typed error
    val passwordError: String? = null,        // ❌ Hardcoded string
)

// 3. Convert to string in UI layer only
@Composable
private fun ValidationError.toErrorString(): String {
    return stringResource(messageResId)
}
```

**Example - DO NOT:**
```kotlin
// ❌ Hardcoded strings in ViewModel
setState { copy(error = "Email is required") }
setEffect { ShowError("Invalid password") }
```

**Example - DO:**
```kotlin
// ✅ Typed errors, UI converts using stringResource()
setState { copy(emailError = ValidationError.EmailRequired) }
setEffect { RegisterEffect.ShowError(AuthError.WrongPassword) }

// In Screen composable:
Text(text = state.emailError?.toErrorString() ?: "")
```

### Error Handling Pattern

- Error types are sealed classes (e.g., `CreateGuestError`, `CreateOtcError`)
- **Preferred**: ViewModels emit typed errors through Effects, UI converts to strings using `@Composable` extensions in `core/utils/ErrorExtensions.kt`
- **Acceptable**: Passing error strings directly through Effects for simpler cases
- Use `error.toErrorStrings()` in composable context to get localized strings from resources

### Effect Collection Pattern

**MANDATORY**: Use `ObserveAsEvents` from `core/utils/Utils.kt` to collect effects in Screens.

`ObserveAsEvents` is a lifecycle-aware collector that ensures effects are only processed when the screen is visible (STARTED state). This prevents crashes if navigation events fire while the app is in the background.

**Example - DO NOT:**
```kotlin
// ❌ Not lifecycle-aware, can cause crashes
LaunchedEffect(Unit) {
    viewModel.effect.collectLatest { effect ->
        when (effect) { ... }
    }
}
```

**Example - DO:**
```kotlin
import com.sage_native.core.utils.ObserveAsEvents

// ✅ Lifecycle-aware, safe for navigation
ObserveAsEvents(viewModel.effect) { effect ->
    when (effect) {
        is MyScreenEffect.NavigateToSuccess -> navController.navigate(Routes.success)
        is MyScreenEffect.ShowToast -> Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
    }
}
```

### Navigation Pattern

ViewModel emits typed Effects, Screen handles navigation logic using `ObserveAsEvents`:

```kotlin
// Effect - feature-specific, ViewModel doesn't know about routes
sealed interface AddGuestDetailsEffect {
    data object NavigateToInviteSuccess : AddGuestDetailsEffect
    data object NavigateToGuestAdded : AddGuestDetailsEffect
}

// Screen - maps effects to routes using ObserveAsEvents
ObserveAsEvents(viewModel.effect) { effect ->
    when (effect) {
        is AddGuestDetailsEffect.NavigateToInviteSuccess ->
            navController.navigate(Routes.guestInviteSuccess)
        is AddGuestDetailsEffect.NavigateToGuestAdded ->
            navController.navigate(Routes.guestAddedScreen)
    }
}
```

Routes are defined in `core/graphs/Routes.kt`.

### DI Module Pattern

**Core DI modules** are located in `core/di/`:
- `GlobalModule.kt` - Global singletons, managers, shared repositories, shared use cases
- `NetworkModule.kt` - Retrofit, OkHttp, token management, interceptors
- `DatabaseModule.kt` - Room database configuration
- `ViewModelModule.kt` - Shared ViewModels

**Feature DI modules** are placed in `features/{feature}/di/{Feature}Module.kt`:
```kotlin
val guestModule = module {
    // Retrofit service
    single<GuestService> { get<Retrofit>().create(GuestService::class.java) }

    // Repository
    singleOf(::GuestRepositoryImpl) { bind<GuestRepository>() }

    // Use Cases
    singleOf(::UpdateGuestUseCase)

    // ViewModels
    viewModelOf(::EditGuestViewModel)
}
```

**Registration**: Add new modules to `MyApplication.kt` in the `startKoin` block:
```kotlin
startKoin {
    modules(
        // Core modules
        globalModule,
        viewModelModule,
        networkModule,
        databaseModule,
        deepLinkModule,
        // Feature modules
        myOccupantsModule,
        supportModule,
        addNewAccessModule,
        notificationsModule,
        participantModule,
        guestModule,
        invitationsModule,
        passwordModule,
        accountCreationModule,
        visitorsModule,
    )
}
```

### Core UI Module

**MANDATORY**: Always use design system values from `:core:ui` module instead of hardcoding values.

Located at `core/ui/src/main/java/com/sage_native/core/ui/`:

#### Theme (`theme/Dimensions.kt`)

```kotlin
// Spacing - use instead of hardcoded dp values
Spacing.None      // 0.dp
Spacing.XXS       // 2.dp
Spacing.XS        // 4.dp
Spacing.SM        // 8.dp
Spacing.MD        // 12.dp
Spacing.DEFAULT   // 16.dp (primary spacing)
Spacing.LG        // 20.dp
Spacing.LG_24     // 24.dp
Spacing.XL        // 32.dp
Spacing.XXL       // 48.dp

// Corner Radius
CornerRadius.SM   // 10.dp
CornerRadius.MD   // 12.dp
CornerRadius.LG   // 16.dp

// Font Sizes
FontSize.XS       // 12.sp
FontSize.SM       // 14.sp
FontSize.MD       // 16.sp
FontSize.LG       // 18.sp
FontSize.XL       // 22.sp

// Component Sizes
ComponentSize.ButtonHeight  // 48.dp
ComponentSize.IconSM        // 24.dp
ComponentSize.IconMD        // 32.dp
```

#### Reusable Components (`components/`)

- `SageCustomButtonComponent` - Standard buttons
- `SageCustomTextFieldComponent` / `SageTextFieldComponent` - Text inputs
- `SagePhoneNumberFieldComponent` - Phone number input with country code picker (in `components/phone/`)
- `SageToggleComponent` - Toggle switches
- `UniversalSingleButtonDialog` / `UniversalTwoChoiceDialog` - Dialogs
- `LoadingViewComponent` - Loading indicators
- `HexagonDayPickerComponent` - Day picker

**Example - DO NOT:**
```kotlin
Modifier.padding(16.dp)  // ❌ Hardcoded
```

**Example - DO:**
```kotlin
Modifier.padding(Spacing.DEFAULT)  // ✅ Uses design system
```

### Module Structure

- `:app` - Main application with features and core
- `:core:ui` - Shared UI components and theme

Core packages in `app/src/main/java/com/sage_native/core/`:
- `presentation/` - BaseViewModel
- `di/` - Core DI modules (GlobalModule, NetworkModule, DatabaseModule, ViewModelModule)
- `network/` - Network utilities, auth interceptors, LiveKit managers (no repositories here)
- `data/` - Room database, local storage, shared repository implementations, managers
- `domain/` - Repository interfaces, shared use cases (auth, user, property)
- `utils/` - Extensions, error handling utilities
- `deeplink/` - Deep link handling with Clean Architecture
- `jsble/` - Bluetooth LE functionality

**Feature-scoped repositories**: Each feature now owns its repository:
```
features/{feature}/
├── domain/repository/{Feature}Repository.kt      # Interface
├── data/repository/{Feature}RepositoryImpl.kt    # Implementation
└── data/remote/{Feature}Service.kt               # Retrofit service
```

**Features with own repositories**:
- `account_creation` - AccountCreationRepository
- `guest` - GuestRepository
- `invitations` - InvitationRepository
- `notifications` - NotificationsRepository
- `participant` - CallRepository
- `password` - PasswordRepository
- `visitors` - VisitorRepository

**Shared repositories** (in `core/data/repository/`):
- `AuthRepositoryImpl` - Authentication
- `UserRepositoryImpl` - User data
- `PropertyRepositoryImpl` - Property data

### Deep Links Architecture

Deep link handling follows Clean Architecture in `core/deeplink/`:

```
core/deeplink/
├── data/
│   ├── DeepLinkDataConstants.kt      # Scheme, paths, log messages
│   ├── DeepLinkParser.kt             # URI parsing logic
│   └── repository/
│       └── DeepLinkRepositoryImpl.kt
├── domain/
│   ├── model/
│   │   └── DeepLinkDestination.kt    # Sealed class of destinations
│   ├── repository/
│   │   └── DeepLinkRepository.kt
│   └── usecase/
│       ├── ParseDeepLinkUseCase.kt
│       └── ConsumePendingDeepLinkUseCase.kt
└── di/
    └── DeepLinkModule.kt
```

#### Deep Link Flow

1. **MainActivity** receives intent with `ACTION_VIEW`
2. **ParseDeepLinkUseCase** parses URI and stores pending destination
3. **LauncherScreen** navigates to destination after authentication

#### Adding New Deep Links

1. Add destination to `DeepLinkDestination` sealed class:
```kotlin
sealed class DeepLinkDestination {
    data object Profile : DeepLinkDestination()
    data object NewDestination : DeepLinkDestination()  // Add here
    data object Unknown : DeepLinkDestination()
}
```

2. Add path constant to `DeepLinkDataConstants`:
```kotlin
object DeepLinkDataConstants {
    const val PATH_PROFILE = "profile"
    const val PATH_NEW_DESTINATION = "new-destination"  // Add here
}
```

3. Add parsing case in `DeepLinkParser.parseCustomScheme()`:
```kotlin
private fun parseCustomScheme(uri: Uri): DeepLinkDestination {
    return when (uri.host ?: uri.pathSegments.firstOrNull()) {
        DeepLinkDataConstants.PATH_PROFILE -> DeepLinkDestination.Profile
        DeepLinkDataConstants.PATH_NEW_DESTINATION -> DeepLinkDestination.NewDestination  // Add here
        else -> DeepLinkDestination.Unknown
    }
}
```

4. Add navigation case in `LauncherScreen`:
```kotlin
LaunchedEffect(deepLinkDestination, uiState.startDestination) {
    if (deepLinkDestination != null && uiState.startDestination == Routes.dashboardView) {
        when (deepLinkDestination) {
            is DeepLinkDestination.Profile -> navController.navigate(Routes.profileView)
            is DeepLinkDestination.NewDestination -> navController.navigate(Routes.newDestination)  // Add here
            is DeepLinkDestination.Unknown -> { }
        }
    }
}
```

5. Add tests in `app/src/test/java/com/sage_native/core/deeplink/`

### Testing Requirements

When refactoring to MVI, create unit tests for:
- **ViewModels** - Test state changes, intent handling, and effect emissions
- **Use Cases** - Test business logic and edge cases
- **Repositories** - Test data layer logic (if complex enough to warrant testing)

Tests use:
- `StandardTestDispatcher` for coroutines
- `InstantTaskExecutorRule` for LiveData
- Mockk for mocking dependencies
- Turbine for Flow assertions

**Reference tests**:
- `features/login/presentation/LoginViewModelTest.kt`
- `features/support/presentation/SupportViewModelTest.kt`

### Architecture Review Checklist

When reviewing a feature for architecture violations, check **ALL** presentation layer files:

#### Files to Review
1. **Contracts** (`contract/`)
   - `{Feature}State.kt` - No DTOs, no data layer models, no one-time events
   - `{Feature}Intent.kt` - User actions only
   - `{Feature}Effect.kt` - One-time side effects (navigation, toasts, etc.)

2. **ViewModel** (`{Feature}ViewModel.kt`)
   - Extends `BaseViewModel`
   - No hardcoded strings (use constants)
   - Uses `setEffect` for navigation, not state

3. **Screen** (`{Feature}Screen.kt`)
   - Collects effects via `ObserveAsEvents(viewModel.effect) { }` (NOT LaunchedEffect)
   - Uses design system values (`Spacing`, `FontSize`, etc.)

4. **Components** (`components/`)
   - **IMPORTANT**: Check ALL child components (tabs, fields, dialogs, etc.)
   - No DTOs or data layer models as parameters
   - Use presentation models or primitives
   - Use design system values, not hardcoded dp/sp

5. **Model** (`model/` or `presentation/model/`)
   - Presentation-specific models only (enums, UI state wrappers)
   - No `@SerializedName` or Gson annotations

#### Common Violations to Look For
- DTOs in State or component parameters
- Response bodies stored in State (should be Effects)
- Hardcoded strings, dp values, format patterns
- Services injected directly into Use Cases
- Missing constants files
- Navigation handled via State instead of Effects
- Using `LaunchedEffect(Unit) { viewModel.effect.collectLatest { } }` instead of `ObserveAsEvents`
- Multiple DTOs/data classes coupled in the same file (each class needs its own file)
- Hardcoded Firestore field names or collection names (use constants)

---

## 11. Push Notifications (FCM)

### Status
- **Android Client:** Fully implemented
- **Firebase Cloud Function:** Created but NOT deployed (requires Blaze plan)

### What's Implemented (Android)

| File | Purpose |
|------|---------|
| `core/notifications/FcmTokenManager.kt` | Manages FCM token storage to Firestore |
| `core/notifications/NotificationHelper.kt` | Creates notification channels, displays notifications |
| `core/notifications/PoslicMessagingService.kt` | Handles incoming FCM messages |
| `AuthDataConstants.kt` | Added `FIELD_FCM_TOKEN = "fcmToken"` |
| `UserDto.kt` | Added `fcmToken` field |
| `FirebaseModule.kt` | Added `FirebaseMessaging` and `FcmTokenManager` DI |
| `AndroidManifest.xml` | Added `POST_NOTIFICATIONS` permission and service |
| `SplashViewModel.kt` | Saves FCM token on app start (if logged in) |
| `LoginViewModel.kt` | Saves FCM token after login |
| `RegisterViewModel.kt` | Saves FCM token after registration |
| `MainActivity.kt` | Handles notification click deep linking |
| `PoslicNavHost.kt` | Added `NotificationNavigationData` for deep linking |

### Cloud Function (Pending Deployment)

Located in `functions/` directory:
- `functions/package.json` - Dependencies
- `functions/index.js` - Trigger on new message, sends FCM to recipient
- `functions/.gitignore` - Ignores node_modules

**To deploy (requires Firebase Blaze plan):**
```bash
cd functions
npm install
cd ..
firebase deploy --only functions
```

### How It Works

1. User logs in/registers → FCM token saved to `users/{uid}/fcmToken` in Firestore
2. New message created in `conversations/{id}/messages/{id}`
3. Cloud Function triggers → reads conversation → finds recipient → gets their FCM token
4. FCM notification sent with `conversationId`, `jobId`, `otherUserId` in data payload
5. `PoslicMessagingService` receives notification → displays via `NotificationHelper`
6. User taps notification → `MainActivity` extracts data → navigates to chat screen

### Without Cloud Function

- App works normally
- FCM tokens are saved (ready for when function is deployed)
- No push notifications when app is in background/killed
- Real-time updates still work when app is open (Firestore listeners)

---

## 12. Address Autocomplete (Photon API)

### Overview

The app uses **Photon** (by Komoot) for address autocomplete functionality. Photon is a free, open-source geocoding API based on OpenStreetMap data.

- **API Endpoint:** `https://photon.komoot.io/api/`
- **Used In:** Edit Profile screen (Address field)
- **Region Limited:** Bosnia and Herzegovina (via bounding box)

### Features

- **Smart Bosnian Character Search:** Works with the app's Bosnian character normalization
- **Debounced Search:** 400ms delay to avoid excessive API calls
- **Minimum Query Length:** 3 characters required before searching
- **BiH Bounding Box:** Results limited to coordinates `15.7,42.5,19.7,45.3`

### Implementation Files

| File | Purpose |
|------|---------|
| `profile/data/PhotonDataConstants.kt` | API URLs, query params, JSON keys |
| `profile/data/remote/PhotonService.kt` | OkHttp service for Photon API calls |
| `profile/data/repository/AddressSearchRepositoryImpl.kt` | Repository implementation |
| `profile/domain/model/AddressSuggestion.kt` | Domain model for suggestions |
| `profile/domain/repository/AddressSearchRepository.kt` | Repository interface |
| `profile/domain/usecase/SearchAddressesUseCase.kt` | Use case with validation |
| `core/di/AppModule.kt` | OkHttpClient singleton |

### AddressSuggestion Model

```kotlin
data class AddressSuggestion(
    val displayAddress: String,  // Full formatted address
    val name: String,            // Place name
    val street: String,
    val houseNumber: String,
    val city: String,
    val state: String,
    val country: String,
    val postcode: String,
    val latitude: Double,
    val longitude: Double
)
```

### How It Works

1. User types in address field (Edit Profile)
2. After 400ms debounce and 3+ characters, `SearchAddressesUseCase` is called
3. `PhotonService` makes GET request to Photon API with BiH bounding box
4. Response is parsed into `AddressSuggestion` list
5. Suggestions appear in dropdown below the text field
6. User taps suggestion → `displayAddress` populates the field

### Dependencies

- **OkHttp** (`com.squareup.okhttp3:okhttp:4.12.0`) - HTTP client for API calls

---

## 13. Email Verification Flow

### Overview

Mandatory email verification is required for all new users. After registration, users must verify their email before accessing the app. The app auto-detects verification status by polling Firebase Auth every 3 seconds.

### Flow Diagram

```
Registration → Send verification email → EmailVerificationScreen (polling)
                                                    ↓
                                         Email verified? → Main App

App Restart → SplashScreen → User logged in? → Email verified? → Main App
                                    ↓                  ↓
                                 Login            EmailVerificationScreen

Login (unverified) → Check verification → EmailVerificationScreen (polling)
                                                    ↓
                                         Email verified? → Main App
```

### Key Behaviors

| Scenario | Behavior |
|----------|----------|
| New registration | Send email → Show verification screen → Poll until verified → Go to Main |
| Login (not verified) | Login success → Check verification → Show verification screen |
| Login (verified) | Login success → Go to Main |
| App restart (not verified) | Splash → Check user + verification → Show verification screen |
| App restart (verified) | Splash → Check user + verification → Go to Main |
| Resend email | 60 second cooldown between sends |
| Logout from verification | Return to Login screen |

### Implementation Files

| File | Purpose |
|------|---------|
| `auth/domain/repository/AuthRepository.kt` | Added `sendVerificationEmail()`, `isEmailVerified()` |
| `auth/data/repository/AuthRepositoryImpl.kt` | Firebase implementation, auto-sends on register |
| `auth/domain/usecase/CheckEmailVerificationUseCase.kt` | Checks email verification status |
| `auth/domain/usecase/SendVerificationEmailUseCase.kt` | Sends verification email |
| `auth/presentation/email_verification/contract/` | State, Intent, Effect contracts |
| `auth/presentation/email_verification/EmailVerificationViewModel.kt` | Polling, resend cooldown logic |
| `auth/presentation/email_verification/EmailVerificationScreen.kt` | UI with resend button, logout |
| `navigation/Routes.kt` | Added `EMAIL_VERIFICATION` route |
| `splash/presentation/SplashViewModel.kt` | Checks verification after getting user |
| `auth/presentation/login/LoginViewModel.kt` | Checks verification after login |
| `auth/presentation/register/RegisterViewModel.kt` | Navigates to verification after register |

### EmailVerificationViewModel Features

- **Auto-polling:** Checks `isEmailVerified()` every 3 seconds
- **Resend cooldown:** 60 second countdown after sending email
- **Automatic navigation:** Navigates to Main when email is verified
- **Logout option:** Returns to Login screen

### Firebase Implementation

```kotlin
// AuthRepositoryImpl.kt

// On registration - auto-send verification email
override suspend fun register(...): User {
    val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
    val firebaseUser = result.user ?: throw Exception("...")

    // ... create user document ...

    // Send verification email
    firebaseUser.sendEmailVerification().await()

    return userDto.toDomain()
}

// Check verification (reloads user to get latest status)
override suspend fun isEmailVerified(): Boolean {
    val user = firebaseAuth.currentUser ?: return false
    user.reload().await()
    val isVerified = user.isEmailVerified

    // Update Firestore if verified
    if (isVerified) {
        firestore.collection("users")
            .document(user.uid)
            .update("emailVerified", true)
            .await()
    }

    return isVerified
}
```

---

## 14. Job Details - Assigned Worker Display

### Overview

When a job transitions from OPEN to IN_PROGRESS (after an offer is accepted), the job details screen shows the assigned worker instead of the applicants list. This allows the job owner to see who is working on their job and navigate to their profile.

### Behavior by Job Status

| Job Status | What's Shown |
|------------|--------------|
| OPEN | Applicants list with message buttons |
| IN_PROGRESS | Assigned worker card (clickable to profile) |
| COMPLETED | Assigned worker card (clickable to profile) |

### Implementation Files

| File | Purpose |
|------|---------|
| `job_details/domain/model/AssignedWorker.kt` | Domain model with userId, name, photoUrl, rating, phone |
| `job_details/domain/repository/JobDetailsRepository.kt` | Added `getAssignedWorker(userId)` method |
| `job_details/data/repository/JobDetailsRepositoryImpl.kt` | Fetches worker info from Firestore users collection |
| `job_details/domain/usecase/GetAssignedWorkerUseCase.kt` | Use case to fetch worker details |
| `job_details/presentation/contract/JobDetailsState.kt` | Added `assignedWorker`, `isLoadingAssignedWorker` |
| `job_details/presentation/contract/JobDetailsIntent.kt` | Added `OnAssignedWorkerClicked` intent |
| `job_details/presentation/JobDetailsViewModel.kt` | Loads assigned worker when job.status != OPEN |
| `job_details/presentation/components/AssignedWorkerSection.kt` | UI component showing worker card |
| `job_details/presentation/JobDetailsScreen.kt` | Conditionally shows applicants or assigned worker |

### Flow

1. User opens job details for their own job
2. ViewModel checks job status:
   - If `OPEN`: Load applicants list
   - If `IN_PROGRESS` or `COMPLETED`: Load assigned worker using `job.assignedTo` field
3. UI displays appropriate section based on job status
4. Clicking on assigned worker navigates to their profile

---

## 15. Job Details - Review Feature

### Overview

When a job is marked as COMPLETED, users can leave a review directly from the Job Details screen. This works in sync with the chat-based review system - reviews left via either location are tracked together.

### Behavior

| Scenario | What's Shown |
|----------|--------------|
| Job COMPLETED, not reviewed | "Ostavite recenziju" (Leave Review) button |
| Job COMPLETED, already reviewed | Checkmark icon with "Već ste ostavili recenziju za ovaj posao" |
| Job not COMPLETED | No review section shown |

### Review Logic

- **Job owner (employer)**: Reviews the assigned worker (TASKER role)
- **Worker who applied**: Reviews the employer (CLIENT role)
- Uses `ProfileRepository.hasReviewedJob(jobId)` to check review status
- Uses `SubmitReviewUseCase` to submit reviews (same as chat screen)

### Implementation Files

| File | Purpose |
|------|---------|
| `job_details/presentation/contract/JobDetailsState.kt` | Added `hasReviewed`, `showReviewDialog`, `reviewRating`, `reviewComment`, `isSubmittingReview` |
| `job_details/presentation/contract/JobDetailsIntent.kt` | Added review intents (`OnShowReviewDialog`, `OnSubmitReview`, etc.) |
| `job_details/presentation/contract/JobDetailsEffect.kt` | Added `ShowReviewSubmittedMessage` effect |
| `job_details/presentation/JobDetailsViewModel.kt` | Added `checkReviewStatus()`, `handleSubmitReview()`, injected `ProfileRepository` and `SubmitReviewUseCase` |
| `job_details/presentation/JobDetailsScreen.kt` | Added review section UI and `LeaveReviewDialog` |

### Rating Notification Flow

When a job is marked as done, the "Ostavite ocjenu" (rating reminder) notification now navigates to the **archived chat** instead of job details, since the chat screen has the review button. However, users can also leave reviews from the Job Details screen if they navigate there directly.

---

## 16. Job Details - Open Chat & Finish Job Buttons

### Overview

For job owners with IN_PROGRESS jobs, the Job Details screen shows two action buttons at the bottom:
- **Left:** "Otvori razgovor" (Open Chat) - navigates to chat with the assigned worker
- **Right:** "Završi posao" (Finish Job) - marks the job as completed

### Button Flow

| Job Status | What's Shown |
|------------|--------------|
| OPEN (own job) | No bottom buttons (shows applicants list) |
| IN_PROGRESS (own job + worker assigned) | Two buttons: "Otvori razgovor" + "Završi posao" |
| COMPLETED (own job, not reviewed) | "Ostavite recenziju" button |
| COMPLETED (own job, reviewed) | Checkmark + "Već ste ostavili recenziju za ovaj posao" |

### Finish Job Flow

1. User clicks "Završi posao" button
2. Confirmation dialog appears (`FinishJobDialog`)
3. After confirming:
   - Conversation is fetched/created
   - Job is marked as completed via `MarkJobAsCompletedUseCase`
   - Job status updates locally to COMPLETED
   - Toast shows "Posao uspješno završen!"
   - Review dialog automatically appears

### Implementation Files

| File | Purpose |
|------|---------|
| `job_details/presentation/contract/JobDetailsState.kt` | Added `showFinishJobDialog`, `isFinishingJob`, `isCheckingReviewStatus` |
| `job_details/presentation/contract/JobDetailsIntent.kt` | Added `OnOpenChatWithWorkerClicked`, `OnShowFinishJobDialog`, `OnConfirmFinishJob` |
| `job_details/presentation/contract/JobDetailsEffect.kt` | Added `ShowJobCompletedMessage` |
| `job_details/presentation/JobDetailsViewModel.kt` | Added `handleOpenChatWithWorker()`, `handleFinishJob()`, injected `MarkJobAsCompletedUseCase` |
| `job_details/presentation/JobDetailsScreen.kt` | Two-button Row layout in bottomBar, `FinishJobDialog` |

### Review Status Check

To prevent a UI glitch where the "Leave Review" button briefly flashes before showing "Already reviewed", the screen waits for `isCheckingReviewStatus` to be `false` before rendering the bottom bar for COMPLETED jobs.

---

## 17. Agreed Price Display

### Overview

When an offer is accepted during negotiation, the agreed price is now displayed on job cards and job details screens. The original price is shown struck through above the agreed price. Employers can send multiple offers while job is OPEN, but cannot change price once deal is struck.

### Behavior

| Location | Display |
|----------|---------|
| Home screen job cards | Original price struck through (white, 70% opacity), agreed price below |
| My Jobs listing cards | Original price struck through in badge, agreed price displayed |
| Job Details screen | Original price struck through, agreed price in Primary color |

### Implementation Files

| File | Purpose |
|------|---------|
| `create_job/data/CreateJobDataConstants.kt` | Added `FIELD_AGREED_PRICE` constant |
| `create_job/data/remote/dto/JobDto.kt` | Added `agreedPrice: Int?` field |
| `create_job/domain/model/Job.kt` | Added `agreedPrice: Int? = null` field |
| `create_job/data/repository/CreateJobRepositoryImpl.kt` | Maps `agreedPrice` from DTO |
| `home/data/repository/HomeRepositoryImpl.kt` | Maps `agreedPrice` from DTO |
| `my_jobs/data/repository/MyJobsRepositoryImpl.kt` | Maps `agreedPrice` from DTO |
| `job_details/data/repository/JobDetailsRepositoryImpl.kt` | Maps `agreedPrice` from DTO |
| `home/presentation/components/JobCard.kt` | Updated `PriceSection` to show agreed price |
| `my_jobs/presentation/components/JobListingCard.kt` | Updated `PriceBadge` to show agreed price |
| `job_details/presentation/JobDetailsScreen.kt` | Shows agreed price with original struck through |
| `messaging/presentation/chat/components/ChatInput.kt` | Offer button hidden after deal is struck |

### Offer Button Logic

- **Job OPEN**: Employer can send offers (including counter-offers during negotiation)
- **Job IN_PROGRESS**: Offer button hidden, price is locked (deal struck)
