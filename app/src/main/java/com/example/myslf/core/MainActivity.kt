package com.example.myslf.core

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.myslf.core.nav.AppNavigation
import com.example.myslf.core.theme.MYSLFTheme
import com.example.myslf.presentation.home.StepsViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.accompanist.permissions.shouldShowRationale
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
@OptIn(ExperimentalPermissionsApi::class)
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private var previousSteps: Int? = null
    private val sensorManager by lazy {
        getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }
    private val sensor: Sensor? by lazy {
        sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
    }

    private val stepsViewModel: StepsViewModel by viewModels()

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (sensor == null) {
            Log.w("MainActivity", "Step counter sensor not available on this device")
        }
        installSplashScreen().apply {
            setKeepOnScreenCondition { false }
        }
        enableEdgeToEdge()
        setContent {
            MYSLFTheme {
                val permission = rememberPermissionState(permission = android.Manifest.permission.ACTIVITY_RECOGNITION)

                // Запрос разрешения
                LaunchedEffect(Unit) {
                    if (!permission.status.isGranted) {
                        permission.launchPermissionRequest()
                    }
                }

                Scaffold(Modifier.fillMaxSize()) {
                    when{
                        sensor==null->{
                            Text(text = "Step counter sensor is not present on this device")
                        }
                        permission.status.isGranted->{
                            val contentPadding = PaddingValues(
                                start = 20.dp,
                                end = 20.dp,
                                top = it.calculateTopPadding(),
                                bottom = it.calculateBottomPadding()
                            )
                            AppNavigation(contentPadding)
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        sensor.let {
            sensorManager.registerListener(stepsViewModel, it, SensorManager.SENSOR_DELAY_FASTEST)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(stepsViewModel)
    }
}