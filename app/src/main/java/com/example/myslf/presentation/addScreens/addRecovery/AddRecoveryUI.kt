package com.example.myslf.presentation.addScreens.addRecovery

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myslf.R
import com.example.myslf.core.theme.Urbanist


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecoveryUI(
    onBackClick: () -> Unit,
    onAddActivityClick: () -> Unit,
    onAddToDiaryClick: () -> Unit,
    onCancelClick: () -> Unit
) {
    var timeYoga by remember { mutableStateOf("") }
    var notesYoga by remember { mutableStateOf("") }
    val activities = listOf(
        Triple("Sleep", "Quality sleep and rest", R.drawable.recovery) to 0xFFF1F1FE,
        Triple("Yoga", "Mind and body balance", R.drawable.yoga) to 0xFFFEF1F8,
        Triple("Meditation", "Calm your mind", R.drawable.meditation) to 0xFFEEFEE2,
        Triple("Massage", "Relax muscles", R.drawable.massage) to 0xFFFEF1F8,
        Triple("Stretching", "Great for flexibility", R.drawable.stretching) to 0xFFF1F1FE,
        Triple("Breathing", "Improve oxygen flow", R.drawable.breathing) to 0xFFF1FDFE,
        Triple("Hot Bath", "Relieve tension", R.drawable.hotbath) to 0xFFEFF6FF
    )

    var expandedActivity by remember { mutableStateOf<String?>(null) }
    var selectedEmoji by remember { mutableStateOf<Int?>(null) }
    var duration by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White // белый фон
                ),
                title = {
                    Text(
                        "Add Recovery",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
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
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Совет
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    // Заголовок с именем и крестиком
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Jessica",
                            fontFamily = Urbanist,
                            fontWeight = FontWeight.Normal,
                            fontSize = 14.sp
                        )
                        Image(
                            painter = painterResource(R.drawable.cancel),
                            contentDescription = "cancel"
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Основной блок: изображение + текст
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Bottom // выравниваем по низу текста
                    ) {
                        // Картинка
                        Image(
                            painter = painterResource(R.drawable.jessica),
                            contentDescription = null,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        // Текстовое сообщение
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    color = Color(0xFFFEF2F2),
                                    shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
                                )
                                .padding(12.dp)
                        ) {
                            Text(
                                text = "\uD83D\uDCA1Recovery Tips Aim for 7-9 hours of sleep per night. Keep a consistent sleep schedule. Consider gentle... Show more",
                                color = Color.Black,
                                fontFamily = Urbanist,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Кнопка Reply
                    OutlinedButton(
                        onClick = {},
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.5.dp, Color(0xFFDCDCDC)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color(
                                0xFFF5F5F5
                            )
                        )
                    ) {
                        Text(
                            "Reply",
                            fontFamily = Urbanist,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color.Black
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Select Recovery Activity
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, shape = RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("Select Recovery Activity", fontWeight = FontWeight.Bold, fontSize = 18.sp)

                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        activities.forEach { (data, bgColor) ->
                            val (title, description, icon) = data
                            val isExpanded = expandedActivity == title

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        width = if (isExpanded) 1.dp else 1.dp,
                                        color = if (isExpanded) Color.Black else Color(0xFFDCDCDC),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                            ) {
                                TransparentOutlinedButton(
                                    onClick = {
                                        expandedActivity = if (isExpanded) null else title
                                    },
                                    color = bgColor,
                                    title = title,
                                    description = description,
                                    icon = icon,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(16.dp) // верх скруглен
                                )
                                // Раскрывающийся блок
                                AnimatedVisibility(
                                    visible = isExpanded,
                                    enter = expandVertically(animationSpec = tween(300)) + fadeIn(),
                                    exit = shrinkVertically(animationSpec = tween(300)) + fadeOut()
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp), // отступ внутри border
                                        verticalArrangement = Arrangement.spacedBy(16.dp)
                                    ) {
                                        when (title) {
                                            "Yoga" -> {
                                                // Заголовок эмоций
                                                Text(
                                                    "How did it feel?",
                                                    fontFamily = Urbanist,
                                                    fontSize = 14.sp,
                                                    fontWeight = FontWeight.Bold
                                                )

                                                // Блок эмоций
                                                val feelings = listOf(
                                                    Pair(R.drawable.poor, "Poor"),
                                                    Pair(R.drawable.fair, "Fair"),
                                                    Pair(R.drawable.good, "Good"),
                                                    Pair(R.drawable.excellent, "Excellent")
                                                )
                                                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                                    for (rowIndex in 0..1) {
                                                        Row(
                                                            horizontalArrangement = Arrangement.spacedBy(
                                                                16.dp
                                                            ),
                                                            modifier = Modifier.fillMaxWidth()
                                                        ) {
                                                            for (colIndex in 0..1) {
                                                                val index = rowIndex * 2 + colIndex
                                                                val (iconRes, label) = feelings[index]
                                                                val isSelected =
                                                                    selectedEmoji == iconRes

                                                                OutlinedButton(
                                                                    onClick = {
                                                                        selectedEmoji = iconRes
                                                                    },
                                                                    modifier = Modifier
                                                                        .weight(1f)
                                                                        .height(80.dp),
                                                                    colors = ButtonDefaults.outlinedButtonColors(
                                                                        containerColor = if (isSelected) Color(
                                                                            0xFFEAEAEA
                                                                        ) else Color.White
                                                                    ),
                                                                    shape = RoundedCornerShape(12.dp),
                                                                    border = BorderStroke(
                                                                        1.dp,
                                                                        Color.Gray
                                                                    ),
                                                                    contentPadding = PaddingValues(8.dp)
                                                                ) {
                                                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                                        Image(
                                                                            painter = painterResource(
                                                                                iconRes
                                                                            ),
                                                                            contentDescription = label,
                                                                            modifier = Modifier.size(
                                                                                24.dp
                                                                            )
                                                                        )
                                                                        Spacer(Modifier.height(8.dp))
                                                                        Text(
                                                                            label,
                                                                            fontSize = 14.sp,
                                                                            color = Color.Black
                                                                        )
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                //Duration
                                                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                                    Text(
                                                        "Duration (minutes)",
                                                        fontSize = 14.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    TextField(
                                                        value = timeYoga,
                                                        onValueChange = { timeYoga = it },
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
                                                                color = Color.Gray
                                                            )
                                                        },
                                                        keyboardOptions = KeyboardOptions(
                                                            keyboardType = KeyboardType.Number
                                                        )
                                                    )
                                                }
                                                // Notes
                                                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                                    Text(
                                                        "Notes (optional, for AI analyses)",
                                                        fontSize = 14.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    TextField(
                                                        value = notesYoga,
                                                        onValueChange = { notesYoga = it },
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
                                                                "Any observations...",
                                                                fontSize = 14.sp,
                                                                color = Color.Gray
                                                            )
                                                        },
                                                        maxLines = 3
                                                    )
                                                }

                                                // Add Activity
                                                OutlinedButton(
                                                    onClick = {},
                                                    modifier = Modifier.fillMaxWidth(),
                                                    shape = RoundedCornerShape(16.dp),
                                                    colors = ButtonDefaults.outlinedButtonColors(
                                                        containerColor = Color(0xFF000000)
                                                    ),
                                                    contentPadding = PaddingValues(vertical = 16.dp)
                                                ) {
                                                    Text(
                                                        "Add Activity",
                                                        fontFamily = Urbanist,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 16.sp,
                                                        color = Color.White
                                                    )
                                                }
                                            }

                                            "Sleep" -> {
                                                Text("Sleep Quality", fontWeight = FontWeight.Bold)

                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun TransparentOutlinedButton(
    onClick: () -> Unit,
    color: Long,
    title: String,
    description: String,
    icon: Int,
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(8.dp)
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        border = BorderStroke(1.dp, Color(0xFFDCDCDC)),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Color.Black
        ),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Иконка с фоном
            Box(
                modifier = Modifier
                    .padding(start = 8.dp, top = 8.dp, bottom = 8.dp)
                    .defaultMinSize(minWidth = 66.dp, minHeight = 66.dp)
                    .background(Color(color), shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .padding(top = 8.dp, bottom = 8.dp)
                    .weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Urbanist
                )
                Text(
                    text = description,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = Urbanist
                )
            }
        }
    }
}