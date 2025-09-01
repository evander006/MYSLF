package com.example.myslf.presentation.addScreens.addWeight

import android.icu.util.LocaleData
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myslf.R
import com.example.myslf.core.theme.Urbanist
import java.nio.file.WatchEvent
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddWeightUI(
    onCancel: () -> Unit,
    addWeightViewModel: AddWeightViewModel = hiltViewModel(),
    goToDayContentUI: () -> Unit
) {
    var selectedKg by remember { mutableStateOf(50) }
    var selectedDecimal by remember { mutableStateOf(0) }
    var selectedUnit by remember { mutableStateOf("kg") }
    val units = listOf("kg", "lb.")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Add Weight",
                            fontWeight = FontWeight.Bold,
                            fontFamily = Urbanist,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { onCancel() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.arrow_right),
                            contentDescription = "Back",
                            tint = Color.Black,
                            modifier = Modifier.size(24.dp).graphicsLayer{
                                rotationX=180f
                            }
                        )
                    }
                },
                actions = {}
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "How much do you weigh today?",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                fontFamily = Urbanist,
                textAlign = TextAlign.Center
            )

            // Вес по центру
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = String.format("%d,%d %s", selectedKg, selectedDecimal, selectedUnit),
                        style = MaterialTheme.typography.displayLarge.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Divider(modifier = Modifier.fillMaxWidth())
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Кнопка Record Weight над пикерами
            Button(
                onClick = {
                    addWeightViewModel.updateWeight(LocalDate.now(), selectedKg, selectedDecimal, selectedUnit)
                    goToDayContentUI()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = "Record Weight",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Пикеры
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                NumberPicker(
                    range = 30..200,
                    selectedValue = selectedKg,
                    onValueChange = { selectedKg = it }
                )

                Spacer(modifier = Modifier.width(8.dp))

                NumberPicker(
                    range = 0..9,
                    selectedValue = selectedDecimal,
                    onValueChange = { selectedDecimal = it }
                )

                Spacer(modifier = Modifier.width(8.dp))

                UnitPicker(
                    items = units,
                    selectedItem = selectedUnit,
                    onValueChange = { selectedUnit = it }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}


@Composable
fun NumberPicker(
    range: IntRange,
    selectedValue: Int,
    onValueChange: (Int) -> Unit
) {
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = range.indexOf(selectedValue))

    LaunchedEffect(selectedValue) {
        listState.animateScrollToItem(range.indexOf(selectedValue))
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
            .width(60.dp)
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(range.count()) { index ->
            val value = range.first + index
            val isSelected = value == selectedValue

            Text(
                text = value.toString(),
                style = if (isSelected) MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                else MaterialTheme.typography.bodyLarge.copy(color = Color.Gray),
                modifier = Modifier
                    .height(40.dp)
                    .clickable { onValueChange(value) },
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun UnitPicker(
    items: List<String>,
    selectedItem: String,
    onValueChange: (String) -> Unit
) {
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = items.indexOf(selectedItem))

    LaunchedEffect(selectedItem) {
        listState.animateScrollToItem(items.indexOf(selectedItem))
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
            .width(60.dp)
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(items.size) { index ->
            val value = items[index]
            val isSelected = value == selectedItem

            Text(
                text = value,
                style = if (isSelected) MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                else MaterialTheme.typography.bodyLarge.copy(color = Color.Gray),
                modifier = Modifier
                    .height(40.dp)
                    .clickable { onValueChange(value) },
                textAlign = TextAlign.Center
            )
        }
    }
}
