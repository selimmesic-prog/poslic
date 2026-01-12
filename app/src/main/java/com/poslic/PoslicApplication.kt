package com.poslic

import android.app.Application
import com.onesignal.OneSignal
import com.onesignal.debug.LogLevel
import com.poslic.core.di.appModule
import com.poslic.core.di.supabaseModule
import com.poslic.features.auth.di.authModule
import com.poslic.features.create_job.di.createJobModule
import com.poslic.features.edit_job.di.editJobModule
import com.poslic.features.home.di.homeModule
import com.poslic.features.job_details.di.jobDetailsModule
import com.poslic.features.messaging.di.messagingModule
import com.poslic.features.my_jobs.di.myJobsModule
import com.poslic.features.profile.di.profileModule
import com.poslic.features.splash.di.splashModule
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class PoslicApplication : Application() {

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        initKoin()
        initOneSignal()
    }

    private fun initOneSignal() {
        // Enable verbose logging for debugging (disable in production)
        if (BuildConfig.DEBUG) {
            OneSignal.Debug.logLevel = LogLevel.VERBOSE
        }

        // Initialize OneSignal
        OneSignal.initWithContext(this, BuildConfig.ONESIGNAL_APP_ID)
    }

    private fun initKoin() {
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@PoslicApplication)
            modules(
                // Core modules
                appModule,
                supabaseModule,
                // Feature modules
                splashModule,
                authModule,
                profileModule,
                createJobModule,
                editJobModule,
                homeModule,
                jobDetailsModule,
                myJobsModule,
                messagingModule,
            )
        }
    }
}
