package com.poslic.core.cache

import com.poslic.features.profile.data.remote.dto.UserProfileDto

/**
 * In-memory cache for user profile data.
 * Reduces Firestore queries by caching profile data during the app session.
 */
class UserProfileCache {
    @Volatile
    private var cachedProfile: UserProfileDto? = null

    @Volatile
    private var cachedUserId: String? = null

    @Volatile
    private var lastFetchTime: Long = 0

    /**
     * Get cached profile if available and not expired.
     * @param userId The user ID to get cached profile for
     * @param maxAgeMs Maximum age of cache in milliseconds (default 5 minutes)
     * @return Cached profile or null if not available/expired
     */
    fun get(userId: String, maxAgeMs: Long = DEFAULT_MAX_AGE_MS): UserProfileDto? {
        val cached = cachedProfile
        val cachedId = cachedUserId

        if (cached == null || cachedId != userId) {
            return null
        }

        val age = System.currentTimeMillis() - lastFetchTime
        if (age > maxAgeMs) {
            return null
        }

        return cached
    }

    /**
     * Store a profile in the cache.
     * @param userId The user ID this profile belongs to
     * @param profile The profile data to cache
     */
    fun set(userId: String, profile: UserProfileDto) {
        cachedProfile = profile
        cachedUserId = userId
        lastFetchTime = System.currentTimeMillis()
    }

    /**
     * Invalidate the cache for a specific user.
     * Call this when the user's profile is updated.
     */
    fun invalidate(userId: String? = null) {
        if (userId == null || userId == cachedUserId) {
            cachedProfile = null
            cachedUserId = null
            lastFetchTime = 0
        }
    }

    /**
     * Clear all cached data.
     * Call this on logout.
     */
    fun clear() {
        cachedProfile = null
        cachedUserId = null
        lastFetchTime = 0
    }

    companion object {
        private const val DEFAULT_MAX_AGE_MS = 5 * 60 * 1000L // 5 minutes
    }
}
