package com.example.data.repository.stepCounter.worker

import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
//import com.example.data.repository.stepCounter.model.StepCount
import com.example.data.repository.stepCounter.repository.StepsRepositoryImpl
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

private const val TAG = " StepCounterWorker"
@RequiresApi(Build.VERSION_CODES.O)

@HiltWorker
class StepCounterWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    val repository: StepsRepositoryImpl,
   // val stepCounter: StepCount
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        val lastSensorValue=repository.getLastSensorValue()
        val stepsSinceLastReboot = getCurrSteps()

        if (stepsSinceLastReboot == 0f) return Result.success()
        val newSteps = (stepsSinceLastReboot - lastSensorValue).toLong()

        if (newSteps>0){
            repository.storeSteps(newSteps,stepsSinceLastReboot)

        }
        return Result.success()
    }

    private fun getCurrSteps(): Float {
        return 0f
    }
}
