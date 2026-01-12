# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.

# Disable R8 optimizations that can break Firebase serialization
-dontoptimize

# Keep Firebase classes
-keepattributes Signature
-keepattributes *Annotation*
-keepattributes EnclosingMethod
-keepattributes InnerClasses

# Firebase Firestore
-keep class com.google.firebase.firestore.** { *; }
-keep class com.google.firebase.auth.** { *; }
-keep class com.google.firebase.Timestamp { *; }

# Keep data classes for Firestore serialization
# Need both -keep (preserve class) and -keepclassmembers (preserve members)
-keep class com.poslic.**.dto.** { *; }
-keep class com.poslic.**.model.** { *; }

# Keep all data classes used with Firestore (explicit)
-keep class com.poslic.features.auth.data.remote.dto.UserDto { *; }
-keep class com.poslic.features.auth.data.remote.dto.LocationDto { *; }
-keep class com.poslic.features.create_job.data.remote.dto.JobDto { *; }
-keep class com.poslic.features.create_job.data.remote.dto.JobLocationDto { *; }
-keep class com.poslic.features.profile.data.remote.dto.UserProfileDto { *; }
-keep class com.poslic.features.profile.data.remote.dto.ReviewDto { *; }

# Keep classes with Firestore annotations
-keep @com.google.firebase.firestore.IgnoreExtraProperties class * { *; }
-keep class * {
    @com.google.firebase.firestore.PropertyName <fields>;
    @com.google.firebase.firestore.PropertyName <methods>;
}
-keep class * {
    @com.google.firebase.firestore.ServerTimestamp <fields>;
}

# Keep all enums (important for .entries.find { it.name == value } patterns)
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
    <fields>;
}

# Keep specific enums used in Firestore serialization
-keep enum com.poslic.features.create_job.domain.model.JobCategory { *; }
-keep enum com.poslic.features.create_job.domain.model.JobSubcategory { *; }
-keep enum com.poslic.features.create_job.domain.model.JobStatus { *; }
-keep enum com.poslic.features.create_job.domain.model.JobTiming { *; }
-keep enum com.poslic.features.create_job.domain.model.BiHEntity { *; }
-keep enum com.poslic.features.create_job.domain.model.FederationCanton { *; }
-keep enum com.poslic.features.create_job.domain.model.RSRegion { *; }
-keep enum com.poslic.features.my_jobs.domain.model.ApplicationStatus { *; }
-keep enum com.poslic.features.messaging.domain.model.MessageType { *; }
-keep enum com.poslic.features.messaging.domain.model.OfferStatus { *; }
-keep enum com.poslic.features.profile.domain.model.ReviewRole { *; }

# Keep domain models
-keep class com.poslic.core.domain.model.** { *; }
-keep class com.poslic.features.**.domain.model.** { *; }

# Kotlin Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepclassmembers class kotlinx.coroutines.** {
    volatile <fields>;
}

# Koin DI
-keepclassmembers class * { public <init>(...); }
-keep class org.koin.** { *; }

# Keep Kotlin metadata for reflection
-keep class kotlin.Metadata { *; }
-keepclassmembers class kotlin.Metadata {
    public <methods>;
}

# Keep @Keep annotated classes with all members
-keep @androidx.annotation.Keep class * { *; }
-keepclassmembers class * {
    @androidx.annotation.Keep *;
}

# Coil image loading
-keep class coil.** { *; }
