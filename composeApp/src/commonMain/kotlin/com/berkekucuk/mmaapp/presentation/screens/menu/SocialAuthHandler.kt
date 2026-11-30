package com.berkekucuk.mmaapp.presentation.screens.menu

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.compose.auth.composable.NativeSignInResult
import io.github.jan.supabase.compose.auth.composable.rememberSignInWithApple
import io.github.jan.supabase.compose.auth.composable.rememberSignInWithGoogle
import io.github.jan.supabase.compose.auth.ComposeAuth
import io.github.jan.supabase.compose.auth.composeAuth
import kotlinx.coroutines.CancellationException
import org.koin.compose.koinInject

class SocialAuthHandler(
    val startGoogleSignIn: () -> Unit,
    val startAppleSignIn: () -> Unit,
)

@Composable
fun rememberSocialAuthHandler(
    supabaseClient: SupabaseClient = koinInject(),
    onSuccess: () -> Unit = {},
    onError: (Throwable) -> Unit = {},
): SocialAuthHandler {
    val googleSignInFailed = remember { mutableStateOf(false) }

    val googleAction = supabaseClient.composeAuth.rememberSignInWithGoogle(
        onResult = { result ->
            if (result is NativeSignInResult.Success && !googleSignInFailed.value) {
                onSuccess()
            }
        },
        onIdToken = { composeAuth, result ->
            googleSignInFailed.value = false
            try {
                ComposeAuth.SIGN_IN_CALLBACK(composeAuth, result)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                googleSignInFailed.value = true
                onError(e)
            }
        }
    )

    val appleAction = supabaseClient.composeAuth.rememberSignInWithApple(
        onResult = { result ->
            if (result is NativeSignInResult.Success) {
                onSuccess()
            }
        }
    )

    return remember(googleAction, appleAction) {
        SocialAuthHandler(
            startGoogleSignIn = { googleAction.startFlow() },
            startAppleSignIn = { appleAction.startFlow() }
        )
    }
}
