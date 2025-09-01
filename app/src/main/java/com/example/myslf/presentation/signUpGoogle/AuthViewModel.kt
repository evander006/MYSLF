package com.example.myslf.presentation.signUpGoogle

import android.util.Log
import android.view.View
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.models.User
import com.example.domain.useCases.SignInWithGoogleUseCase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    //private val signInWithGoogleUseCase: SignInWithGoogleUseCase,
): ViewModel() {
    private val _authState= MutableStateFlow<AuthState>(AuthState.Idle)
    private val _signedUser= MutableStateFlow<User?>(null)
    val signedUser=_signedUser.asStateFlow()
    val authState=_authState.asStateFlow()

    fun signUpUser(idToken: String) {
        _authState.value = AuthState.Loading

        val credential = GoogleAuthProvider.getCredential(idToken, null)
        FirebaseAuth.getInstance().signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _authState.value = AuthState.Success
                } else {
                    _authState.value = AuthState.Error(task.exception?.message ?: "Auth failed")
                }
            }
    }

    sealed class AuthState{
        data object Idle: AuthState()
        data object Loading: AuthState()
        data object Success: AuthState()
        data class Error(val message: String) : AuthState()
    }
}