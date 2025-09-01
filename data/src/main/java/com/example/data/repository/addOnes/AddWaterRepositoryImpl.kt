package com.example.data.repository.addOnes

import android.util.Log
import com.example.domain.repository.AddWaterRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ServerValue
import kotlinx.coroutines.tasks.await
import java.time.LocalDate
import javax.inject.Inject

class AddWaterRepositoryImpl @Inject constructor(): AddWaterRepository {
    private val database= FirebaseDatabase.getInstance().reference
    val uid=getUserUid()

    private fun getUserUid(): String{
        return FirebaseAuth.getInstance().currentUser?.uid.toString()
    }
    override suspend fun chooseWaterAmount(date:LocalDate,mlWater: Long) {
        val userRef=database.child("users").child(uid)
        userRef.child("waterHistory").child(date.toString()).setValue(ServerValue.increment(mlWater))
    }

    override suspend fun showWaterDrunk(date: LocalDate): Long {
        val ref=database.child("users").child(uid).child("waterHistory").child(date.toString())
        return try {
            val snapshot=ref.get().await()
            snapshot.getValue(Long::class.java) ?:0L
        }catch (e: Exception){
            Log.e("AddWaterRepositoryImpl", "Error loading water drunk: ${e.message}")
            0L
        }
    }
}