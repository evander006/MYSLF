package com.example.data.repository.stepCounter.repository

import android.content.ContentValues.TAG
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
//import com.example.data.repository.stepCounter.dao.StepsDao
//import com.example.data.repository.stepCounter.model.StepCount
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ServerValue
import kotlinx.coroutines.tasks.await
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
class StepsRepositoryImpl @Inject constructor(
) {
    private val formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME
    private val database= FirebaseDatabase.getInstance().reference
    private fun getUserUid(): String{
        return FirebaseAuth.getInstance().currentUser?.uid ?: throw IllegalStateException("User not logged")
    }
    suspend fun storeSteps(newSteps:Long, lastSensorValue: Float) {
        val uid=getUserUid()
        val date= LocalDate.now().toString()
        val userRef=database.child("users").child(uid)
        userRef.child("todaySteps").setValue(ServerValue.increment(newSteps))
        userRef.child("lastSensorValue").setValue(lastSensorValue)
        userRef.child("stepsHistory").child(date).setValue(ServerValue.increment(newSteps))
    }

    suspend fun saveSteps(steps: Long){
        val uid=getUserUid()
        val today= LocalDate.now().toString()
        val ref=database.child("users").child(uid).child("stepsHistory").child(today)
        try {
            val snapshot=ref.get().await()
            val currSteps=snapshot.getValue(Long::class.java)
            ref.setValue(currSteps?.plus(steps)).await()

        }catch (e: Exception){
            Log.e("StepsRepositoryImpl", "Error saving steps: ${e.message}")

        }
    }

    suspend fun loadTodaySteps(): Long {
        val uid=getUserUid()
        val ref=database.child("users").child(uid).child("todaySteps")

        return try {
            val snapshot = ref.get().await()
            snapshot.getValue(Long::class.java) ?: 0L
        }catch (e: Exception){
            Log.e("StepsRepositoryImpl", "Error loading steps: ${e.message}")
            0L
        }
    }
    suspend fun getLastSensorValue(): Float{
        val uid=getUserUid()
        val ref=database.child("users").child(uid).child("lastSensorValue")

        return try {
            val snapshot=ref.get().await()
            snapshot.getValue(Float::class.java) ?: -1f
        }catch (e: Exception){
            Log.e("StepsRepositoryImpl", "Error loading last sensor value: ${e.message}")
            -1f
        }
    }
    suspend fun loadStepsForDate(date: LocalDate): Long {
        val uid = getUserUid()
        val ref = database.child("users").child(uid).child("stepsHistory").child(date.toString())
        return try {
            val snapshot = ref.get().await()
            snapshot.getValue(Long::class.java) ?: 0L
        } catch (e: Exception) {
            Log.e("StepsRepositoryImpl", "Error loading steps: ${e.message}")
            0L
        }
    }

}
