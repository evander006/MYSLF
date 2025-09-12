package com.example.myslf.presentation.home.ui

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myslf.R
import com.example.myslf.core.theme.Urbanist
import com.example.myslf.presentation.addScreens.addWater.AddWaterViewModel
import com.example.myslf.presentation.addScreens.addWeight.AddWeightViewModel
import com.example.myslf.presentation.home.StepsViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DayContentUI(viewModel: StepsViewModel=hiltViewModel(),
                 addWaterViewModel: AddWaterViewModel=hiltViewModel(),
                 addWeightViewModel: AddWeightViewModel=hiltViewModel(),
                 openStepsCategory:()->Unit) {
    val STEPS_GOAL = 1000L
    var selectedDate by remember { mutableStateOf(LocalDate.now()) }

    // Подписка на шаги выбранной даты с начальным значением 0
    val stepsForSelectedDate by viewModel.stepsForSelectedDate
        .collectAsStateWithLifecycle()

    val formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.getDefault())
    val formattedDate = selectedDate.format(formatter)

    val progressFraction = (stepsForSelectedDate.toFloat() / STEPS_GOAL).coerceAtMost(1f)

    val chosenWaterAmount by addWaterViewModel.chosenWaterAmount.collectAsStateWithLifecycle()
    val allWaterDrunk by addWaterViewModel.allWaterDrunk.collectAsStateWithLifecycle()

    val GLASS_SIZE = 250L
    val totalGlasses = 5
    val glassesFilled = ((allWaterDrunk ?: 0L) / GLASS_SIZE).toInt().coerceAtMost(totalGlasses)

    val chosenWeight by addWeightViewModel.chosenWeight.collectAsStateWithLifecycle()

    LaunchedEffect(selectedDate) {
        addWaterViewModel.showWaterDrunk(selectedDate)
        viewModel.loadSteps(selectedDate)
        addWeightViewModel.loadWeightForDate(selectedDate)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F8F8))
    ) {
        // Today Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp) // square size
                        .clip(RoundedCornerShape(8.dp)) // rounded corners
                        .border(1.dp, Color(0xFFDCDCDC), RoundedCornerShape(8.dp)) // border
                        .clickable {
                            selectedDate=selectedDate.minusDays(1)
                            viewModel.loadSteps(selectedDate)
                        }
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ){
                    Icon(
                        painter = painterResource(R.drawable.arrow_right),
                        contentDescription = null,
                        modifier = Modifier
                            .graphicsLayer {
                            rotationZ = 180f
                        },
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(if (selectedDate== LocalDate.now()) "Today" else formattedDate, fontWeight = FontWeight.Bold)
                    Text(if (selectedDate== LocalDate.now()) "$formattedDate" else "", color = Color.Gray)
                }
                Box(
                    modifier = Modifier
                        .size(48.dp) // square size
                        .clip(RoundedCornerShape(8.dp)) // rounded corners
                        .border(1.dp, Color(0xFFDCDCDC), RoundedCornerShape(8.dp)) // border
                        .clickable(enabled = selectedDate.isBefore(LocalDate.now())) {
                            selectedDate=selectedDate.plusDays(1)
                            viewModel.loadSteps(selectedDate)

                        }
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ){
                    Icon(painter = painterResource(R.drawable.arrow_right), contentDescription = null,)
                }
            }
        }

        // Jessica Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                        Text("Jessica", fontFamily = Urbanist, fontWeight = FontWeight.Normal, fontSize = 14.sp)
                        Image(painterResource(R.drawable.cancel), contentDescription = "cancel")
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        // Circular Image
                        Image(
                            painter = painterResource(R.drawable.jessica),
                            contentDescription = null,
                            modifier = Modifier
                                .size(48.dp) // adjust size as needed
                                .clip(CircleShape)
                        )
                        Spacer(modifier = Modifier.width(12.dp)) // spacing between image and text
                        // Text block
                        Box(Modifier.fillMaxSize()
                            .background(shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp), color =  Color(0xFFFEF2F2))
                            .weight(1f).padding(12.dp)){
                            Text(
                                text = "Given your excellent recovery sleep (8.2 hours), go with HIIT for 20-25 minutes. Your body is well-rested and ready for intensity!🔥 Show more",
                                color = Color.Black,
                                fontFamily = Urbanist,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }

                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    val options = listOf("Yes", "No", "5 min", "10 min", "20 min", "Good")

                    Row(Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        options.forEach {
                            TransparentOutlinedButton(it) { }
                        }
                    }
                    Button(onClick = {},
                        Modifier.fillMaxWidth().padding(top = 18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFF5F5F5)
                        )) {
                        Text("Reply", fontFamily = Urbanist, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    }
                }
            }
        }

        // Workout Section
        item {
            SectionCard(
                title = "Workout",
                items = listOf(
                    "Walking" to "120 min | 450 cal",
                    "Boost Your Mobility" to "30 min | 250 cal",
                    "Athlete" to "25 min | 150 cal"
                ),
                icon = painterResource(R.drawable.workout),
                onClick = {}
            )
        }

        // Nutrition
        item {
            InfoCard(
                title = "Nutrition",
                value = "1850",
                calorieGoal = "2000",
                progress = 1850f / 2000f,
                icon = painterResource(R.drawable.nutrition)
            ){}
        }

// Weight
        item {
            InfoCard(
                title = "Weight",
                value = chosenWeight?.let { "%.1f %s".format(it.weight, it.unit) } ?: "--",
                icon = painterResource(R.drawable.weight)
            ){}
        }

// Water
        item {
            InfoCard(
                title = "Water",
                glasses = glassesFilled,
                totalGlasses = 5,
                icon = painterResource(R.drawable.water)
            ){}
        }

// Steps
        item {
            InfoCard(
                title = "Steps",
                value = "$stepsForSelectedDate",
                stepGoal = STEPS_GOAL.toString(),
                progress = progressFraction,
                icon = painterResource(R.drawable.steps)
            ){
                openStepsCategory()
            }
        }

// Recovery
        item {
            InfoCard(
                title = "Recovery",
                value = "Yoga, Sleep",
                icon = painterResource(R.drawable.recovery)
            ){}
        }

    }
}

@Composable
fun SectionCard(
    title: String,
    items: List<Pair<String, String>>,
    icon: Painter,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() }, // чтобы можно было кликнуть по карточке
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // Верхняя строка: иконка + заголовок + стрелка
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = icon,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = Color.Unspecified,
                        )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(title, fontWeight = FontWeight.Bold)
                }

                Icon(
                    tint = Color.Unspecified,
                    painter = painterResource(id = R.drawable.arrow_right),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            items.forEach {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(it.first)
                    Text(it.second, color = Color.Gray)
                }
            }
        }
    }
}


@Composable
fun InfoCard(
    title: String,
    value: String = "",
    icon: Painter,
    stepGoal: String? = null,      // для шагов
    calorieGoal: String? = null,   // для калорий
    progress: Float? = null,       // для прогресса
    glasses: Int = 0,              // количество выпитых стаканов
    totalGlasses: Int = 0,         // всего стаканов
    openCategory:()->Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp),
        onClick = {openCategory()}

    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
        ) {
            // Верхняя строка
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(icon, contentDescription = null, tint = Color.Unspecified)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    when {
                        title == "Water" && totalGlasses > 0 -> {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                repeat(totalGlasses) { index ->
                                    val iconRes = if (index < glasses) {
                                        R.drawable.smallwatericonfilled
                                    } else {
                                        R.drawable.smallwatericon
                                    }
                                    Icon(
                                        painter = painterResource(id = iconRes),
                                        contentDescription = null,
                                        tint = Color.Unspecified,
                                        modifier = Modifier
                                            .size(18.dp)
                                            .padding(horizontal = 2.dp)
                                    )
                                }
                            }
                        }
                        title == "Nutrition" && calorieGoal != null -> {
                            Text("$value / $calorieGoal", color = Color.Black)
                        }
                        title == "Steps" && stepGoal != null -> {
                            Text("$value / $stepGoal", color = Color.Black)
                        }
                        title == "Weight" -> {
                            Text(value, color = Color.Black)
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        painter = painterResource(id = R.drawable.arrow_right),
                        contentDescription = null,
                        tint = Color(0xFF9E9E9E),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            // Прогрессбар
            if ((title == "Nutrition" && progress != null) ||
                (title == "Steps" && progress != null) ||
                (title == "Water" && totalGlasses > 0)
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                val indicatorProgress = when(title) {
                    "Water" -> glasses.toFloat() / totalGlasses
                    else -> progress ?: 0f
                }
                LinearProgressIndicator(
                    progress = indicatorProgress,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(2.dp)),
                    color = Color(0xFF212121),
                    trackColor = Color(0xFFE0E0E0)
                )
            }
        }
    }
}


@Composable
fun TransparentOutlinedButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = {onClick()},
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color(0xFFDCDCDC)),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Color.Black
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 13.dp)
    ) {
        Text(text)
    }
}