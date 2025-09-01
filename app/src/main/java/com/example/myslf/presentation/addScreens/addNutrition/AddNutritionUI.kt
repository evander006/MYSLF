package com.example.myslf.presentation.addScreens.addNutrition

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myslf.R
import com.example.myslf.core.theme.Urbanist
import com.example.myslf.presentation.home.ui.DayContentUI
import com.example.myslf.presentation.home.ui.WeekContentUI


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNutritionUI(onAddToDiaryClick:()-> Unit,onBackClick:()-> Unit, onCancelClick:()-> Unit) {
    var chosenWayToAdd by remember { mutableStateOf("Manual") }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White // белый фон
                ),
                title = {
                    Text(
                        "Add Nutrition",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {onBackClick()}) {
                        Image(
                            painter = painterResource(R.drawable.arrow_right),
                            contentDescription = "Back",
                            modifier = Modifier.graphicsLayer {
                                rotationY = 180f
                            }
                        )
                    }
                }
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White) // белый фон
                    .padding(all = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(
                    contentPadding = PaddingValues(vertical = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    onClick = { onCancelClick() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        "Cancel",
                        color = Color.Black,
                        fontSize = 16.sp,
                        fontFamily = Urbanist,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.width(16.dp))
                Button(
                    contentPadding = PaddingValues(vertical = 16.dp),
                    onClick = { onAddToDiaryClick() },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                ) {
                    Text(
                        "Add to Diary",
                        fontSize = 16.sp,
                        color = Color.White,
                        fontFamily = Urbanist,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

    ) {
        Column(Modifier.padding(it).fillMaxSize().background(Color(0xFFFBFBFB))) {
            Column(Modifier.padding(horizontal = 10.dp, vertical = 12.dp).fillMaxSize().clip(RoundedCornerShape(12.dp)).background(Color.White)) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFEFEFEF)) // светло-серый, чтобы белый текст был виден
                        .height(48.dp)
                        .padding(4.dp) // отступ от краев контейнера до кнопок 4dp
                ) {
                    // Manual
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(8.dp)) // радиус кнопки 8dp
                            .background(if (chosenWayToAdd == "Manual") Color.White else Color.Transparent)
                            .clickable { chosenWayToAdd = "Manual" },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Manual",
                            color = Color.Black,
                            fontFamily = Urbanist,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(modifier = Modifier.width(4.dp))

                    // Photo
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(8.dp)) // радиус кнопки 8dp
                            .background(if (chosenWayToAdd == "Photo") Color.White else Color.Transparent)
                            .clickable { chosenWayToAdd = "Photo" },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Photo",
                            color = Color.Black,
                            fontFamily = Urbanist,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Box(modifier = Modifier.fillMaxSize()) {
                    when (chosenWayToAdd) {
                        "Manual" -> ManualAddNutritionUI()
                        "Photo" -> PhotoAddNutritionUI()
                    }
                }
            }

        }
    }
}