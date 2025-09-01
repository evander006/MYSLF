package com.example.myslf.presentation.addScreens.addWater

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myslf.R
import com.example.myslf.core.theme.Urbanist
import java.time.LocalDate

@Composable
fun AddWaterScreen(
    addWaterViewModel: AddWaterViewModel = hiltViewModel(),
    goBack: () -> Unit,
    goToDayScreenUI: () -> Unit
) {
    var indexSelected by remember { mutableIntStateOf(-1) }
    val quickAddOptions = listOf(150L, 250L, 300L, 350L)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
            .padding(16.dp)
    ) {
        // ✅ Top Bar с иконкой стрелки
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { goBack() }) {
                Icon(
                    painter = painterResource(id = R.drawable.arrow_right), // твоя иконка
                    contentDescription = "Back",
                    modifier = Modifier
                        .size(24.dp)
                        .rotate(180f), // ✅ Поворот стрелки
                    tint = Color.Black
                )
            }
            Text("Add Water", fontFamily = Urbanist, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.width(48.dp)) // чтобы выровнять
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ✅ Motivation Card (без изменений)
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Jessica", fontFamily = Urbanist, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Icon(
                        painter = painterResource(R.drawable.cancel),
                        contentDescription = null
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.jessica),
                        contentDescription = null,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Some motivation text about water",
                        fontFamily = Urbanist,
                        color = Color.Black,
                        modifier = Modifier
                            .background(Color(0xFFFFF0F0), shape = RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        fontSize = 14.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF5F5F5)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text("Reply", fontFamily = Urbanist, color = Color.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ✅ Quick Add Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Quick Add", fontFamily = Urbanist, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    quickAddOptions.forEachIndexed { index, amount ->
                        val isSelected = index == indexSelected
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .border(
                                    width = 1.dp,
                                    color = if (isSelected) Color.Black else Color(0xFFE0E0E0),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .background(if (isSelected) Color(0xFFF5F5F5) else Color.White)
                                .padding(vertical = 12.dp)
                                .clickable {
                                    indexSelected = index
                                    addWaterViewModel.setChosenWaterAmount(amount)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "$amount ml",
                                fontFamily = Urbanist,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) Color.Black else Color.Gray
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // ✅ Нижние кнопки как на скрине
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { goBack() },
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White)
            ) {
                Text("Cancel", fontFamily = Urbanist, color = Color.Black, fontSize = 16.sp)
            }

            Button(
                onClick = {
                    addWaterViewModel.incrementWaterAmount(LocalDate.now())
                    goToDayScreenUI()
                },
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Add to Diary", fontFamily = Urbanist, color = Color.White, fontSize = 16.sp)
            }
        }
    }
}
