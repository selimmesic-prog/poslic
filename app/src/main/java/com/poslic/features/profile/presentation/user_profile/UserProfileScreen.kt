package com.poslic.features.profile.presentation.user_profile

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.poslic.R
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.core.utils.ObserveAsEvents
import com.poslic.features.profile.presentation.profile.components.ProfileHeader
import com.poslic.features.profile.presentation.profile.components.ProfileStats
import com.poslic.features.profile.presentation.profile.components.ReviewsSection
import com.poslic.features.profile.presentation.user_profile.contract.UserProfileEffect
import com.poslic.features.profile.presentation.user_profile.contract.UserProfileIntent
import com.poslic.features.profile.presentation.user_profile.contract.UserProfileState
import org.koin.androidx.compose.koinViewModel

/**
 * User Profile screen showing another user's public profile.
 */
@Composable
fun UserProfileScreen(
    userId: String,
    onNavigateBack: () -> Unit,
    viewModel: UserProfileViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Load profile on first composition
    LaunchedEffect(userId) {
        viewModel.onIntent(UserProfileIntent.LoadProfile(userId))
    }

    // Handle effects
    ObserveAsEvents(viewModel.effect) { effect ->
        when (effect) {
            is UserProfileEffect.NavigateBack -> onNavigateBack()
            is UserProfileEffect.ShowError -> {
                Toast.makeText(
                    context,
                    context.getString(effect.error.messageResId),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    UserProfileScreenContent(
        state = state,
        onIntent = viewModel::onIntent
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun UserProfileScreenContent(
    state: UserProfileState,
    onIntent: (UserProfileIntent) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.profile)) },
                navigationIcon = {
                    IconButton(onClick = { onIntent(UserProfileIntent.OnBackClicked) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = Primary
                )
            } else if (state.profile != null) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(Spacing.Default)
                ) {
                    // Profile header
                    ProfileHeader(profile = state.profile)

                    Spacer(modifier = Modifier.height(Spacing.XL))

                    // Stats
                    ProfileStats(profile = state.profile)

                    Spacer(modifier = Modifier.height(Spacing.XL))

                    // Contact info (if visible)
                    if (state.isContactVisible) {
                        ContactInfoCard(
                            phone = state.profile.phone,
                            email = state.profile.email
                        )
                        Spacer(modifier = Modifier.height(Spacing.XL))
                    }

                    // Bio
                    if (state.profile.bio.isNotBlank()) {
                        Text(
                            text = stringResource(R.string.bio),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.height(Spacing.SM))
                        Text(
                            text = state.profile.bio,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(Spacing.XL))
                    }

                    // Reviews
                    ReviewsSection(
                        selectedRole = state.selectedReviewTab,
                        clientRating = state.profile.clientRating,
                        taskerRating = state.profile.taskerRating,
                        clientReviewCount = state.profile.clientReviewCount,
                        taskerReviewCount = state.profile.taskerReviewCount,
                        onRoleSelected = { onIntent(UserProfileIntent.OnReviewTabSelected(it)) },
                        isLoading = state.isReviewsLoading
                    )

                    Spacer(modifier = Modifier.height(Spacing.XL))
                }
            }
        }
    }
}

@Composable
private fun ContactInfoCard(
    phone: String,
    email: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(Spacing.Default)
        ) {
            if (phone.isNotBlank()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = null,
                        tint = Primary
                    )
                    Spacer(modifier = Modifier.width(Spacing.SM))
                    Text(
                        text = phone,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            if (phone.isNotBlank() && email.isNotBlank()) {
                Spacer(modifier = Modifier.height(Spacing.SM))
            }

            if (email.isNotBlank()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = null,
                        tint = Primary
                    )
                    Spacer(modifier = Modifier.width(Spacing.SM))
                    Text(
                        text = email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
