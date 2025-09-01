package com.example.data.repository

import com.example.domain.models.User
import com.example.domain.repository.GoogleSignUpRepository
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

class AuthRepositoryImpl(
    private val firebaseAuth: com.google.firebase.auth.FirebaseAuth,
    //private val googleSignInClient: GoogleSignInClient
): GoogleSignUpRepository {
    override suspend fun signInWithGoogle(idToken: String): User {
        val credential= GoogleAuthProvider.getCredential(idToken,null)
        val res=firebaseAuth.signInWithCredential(credential).await()
        val firebaseUser=res.user ?: throw Exception("SignIn failed")
        return User(
            uid = firebaseUser.uid,
            name = firebaseUser.displayName,
            email = firebaseUser.email,
            photoUrl = firebaseUser.photoUrl.toString()
        )
    }
}