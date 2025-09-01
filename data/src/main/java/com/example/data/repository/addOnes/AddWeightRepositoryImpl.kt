package com.example.data.repository.addOnes

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.domain.models.WeightEntry
import com.example.domain.repository.AddWeightRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.suspendCancellableCoroutine
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import kotlin.coroutines.resume

@RequiresApi(Build.VERSION_CODES.O)
class AddWeightRepositoryImpl @Inject constructor(): AddWeightRepository {
    private val database= FirebaseDatabase.getInstance().reference
    val uid=getUserUid()

    private fun getUserUid(): String{
        return FirebaseAuth.getInstance().currentUser?.uid.toString()
    }
    override suspend fun updateWeight(date:LocalDate, weight: Float, unit: String): WeightEntry {
        val userRef=database.child("users")
            .child(uid)
            .child("weightHistory")
            .child(date.toString())
        val time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"))
        val weightEntry= WeightEntry(weight, unit)
        userRef.child(time).setValue(weightEntry)
        return weightEntry
    }

    override suspend fun getLatestWeight(date: LocalDate): WeightEntry? = suspendCancellableCoroutine {cont->
        val userRef=database.child("users")
            .child(uid)
            .child("weightHistory")
            .child(date.toString())
        userRef.orderByKey().limitToLast(1).addListenerForSingleValueEvent(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val lastEntry = snapshot.children.lastOrNull()?.getValue(WeightEntry::class.java)
                cont.resume(lastEntry, null)
            }

            override fun onCancelled(error: DatabaseError) {
                cont.resume(null, null)
            }

        })
    }

}
