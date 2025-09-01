package com.example.myslf.presentation.addScreens.addNutrition

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myslf.R
import com.example.myslf.core.theme.Urbanist

@Composable
fun ManualAddNutritionUI() {

    var time by remember { mutableStateOf("30") }
    var foods by remember { mutableStateOf("e.g. apple, chciken") }
    var calories by remember { mutableStateOf("0") }
    // Список кнопок
    val meals = listOf(
        Triple("Breakfast", 0xFFEEFEE2, R.drawable.breakfast),
        Triple("Lunch", 0xFFF1FDFE, R.drawable.lunch),
        Triple("Dinner", 0xFFF1F1FE, R.drawable.dinner),
        Triple("Snack", 0xFFFEF1F8, R.drawable.snack)
    )
    Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp).background(Color.White).verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(20.dp))
        Divider(color = Color.LightGray, thickness = 1.dp)
        Spacer(Modifier.height(20.dp))

        Text("Meal Name *",fontFamily = Urbanist, fontWeight = FontWeight.Bold, fontSize = 14.sp)

        // Разбиваем на ряды по 2 кнопки
        Column(Modifier.fillMaxWidth(),verticalArrangement = Arrangement.spacedBy(12.dp)) {
            for (i in meals.indices step 2) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Первая кнопка
                    val (text1, color1, icon1) = meals[i]
                    MealCategoryButton(
                        onClick = {},
                        colorLong = color1,
                        text = text1,
                        icon = icon1,
                        onCheckedChange = {},
                        modifier = Modifier.weight(1f)
                    )

                    // Вторая кнопка, если есть
                    if (i + 1 < meals.size) {
                        val (text2, color2, icon2) = meals[i + 1]
                        MealCategoryButton(
                            onClick = {},
                            colorLong = color2,
                            text = text2,
                            icon = icon2,
                            onCheckedChange = {},
                            modifier = Modifier.weight(1f)

                        )
                    }else {
                        Spacer(modifier = Modifier.weight(1f)) // чтобы выровнять ряд
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))

        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                "Time (optional)",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            TextField(
                value = time,
                onValueChange = { time = it },
                leadingIcon = {
                    Image(
                        painterResource(R.drawable.timecircle),
                        ""
                    )
                },
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF5F5F5),
                    unfocusedContainerColor = Color(
                        0xFFF5F5F5
                    ),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                placeholder = {
                    Text(
                        "30",
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }
        Row(Modifier.padding(top = 16.dp, bottom = 20.dp)){
            Box(Modifier.clip(RoundedCornerShape(8.dp)).background(Color.Black)){
                Icon(imageVector = Icons.Default.Check, "", tint = Color.White)
            }
            Spacer(Modifier.width(12.dp))
            Text("Save time for future meals",fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                "Search foods",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            TextField(
                value = foods,
                onValueChange = { foods = it },
                leadingIcon = {
                    Image(
                        imageVector = Icons.Default.Search,
                        "",

                    )
                },
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF5F5F5),
                    unfocusedContainerColor = Color(
                        0xFFF5F5F5
                    ),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                placeholder = {
                    Text(
                        "e.g. apple, chicken",
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text
                )
            )
        }
        Spacer(Modifier.height(20.dp))
        Divider(color = Color.LightGray, thickness = 1.dp)
        Spacer(Modifier.height(20.dp))
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                "Enter calories manually",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            TextField(
                value = calories,
                onValueChange = { calories = it },
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF5F5F5),
                    unfocusedContainerColor = Color(
                        0xFFF5F5F5
                    ),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                placeholder = {
                    Text(
                        "0",
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }
        Spacer(Modifier.height(16.dp))
    }
}


@Composable
fun MealCategoryButton(
    onClick: () -> Unit,
    colorLong: Long,
    text: String,
    icon: Int,
    checked: Boolean = false,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    modifier: Modifier = Modifier // добавляем модификатор для внешнего Row
) {
    Button(
        onClick = { onClick() },
        modifier = modifier, // используем переданный modifier
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color(0xFFDCDCDC)),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Color.Black
        ),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Иконка с фоном
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color(colorLong), shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Текст
            Text(
                text = text,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = Urbanist,
                modifier = Modifier.weight(1f).padding(top = 14.dp, bottom = 14.dp,)
            )

            // Круглый чекбокс
            if (onCheckedChange != null) {
                Box(Modifier.clip(RoundedCornerShape(8.dp)).background(Color.Black)){
                    Icon(imageVector = Icons.Default.Check, "", tint = Color.White)
                }
            }
        }
    }
}

