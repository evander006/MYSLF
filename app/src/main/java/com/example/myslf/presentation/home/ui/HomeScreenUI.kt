package com.example.myslf.presentation.home.ui

import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.foundation.BorderStroke
import com.example.myslf.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.myslf.core.theme.Urbanist
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch
import org.burnoutcrew.reorderable.detectReorderAfterLongPress
import org.burnoutcrew.reorderable.reorderable
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale
import kotlin.Unit
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myslf.presentation.home.ui.drawer.draggedViewModel.DraggedViewModel
import org.burnoutcrew.reorderable.NoDragCancelledAnimation
import org.burnoutcrew.reorderable.ReorderableItem
import org.burnoutcrew.reorderable.rememberReorderableLazyGridState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenUI(draggedViewModel: DraggedViewModel = viewModel(),
                 openAddWaterUI:()->Unit,
                 openAddWeightUI:()-> Unit,
                 openAddRecovery:()-> Unit,
                 openAddNutrition:()->Unit,
                 openStepsCategory:()->Unit
                 ) {
    val data = draggedViewModel.listItems
    val navItems=draggedViewModel.navItems
    val state = rememberReorderableLazyGridState(dragCancelledAnimation = NoDragCancelledAnimation(),
        onMove = { from, to ->
            draggedViewModel.move(from.index,to.index)
        })
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    var itemSelected by remember { mutableStateOf("Day") }
    val account= FirebaseAuth.getInstance().currentUser
    val photoUrl=account?.photoUrl
    val currMonth= LocalDate.now().month.getDisplayName(TextStyle.FULL, Locale.getDefault())
    var sheetOpen by remember { mutableStateOf(false) }
    val sheetState=rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope= rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet(Modifier.width(300.dp), drawerContainerColor = Color.White) {
                Column(Modifier.fillMaxHeight().padding(horizontal = 16.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement =Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("MYSLF", style = MaterialTheme.typography.titleLarge, color = Color.Red)
                        Icon(Icons.Default.Close, "", tint = Color.Gray, modifier = Modifier.clickable{
                            scope.launch {
                                drawerState.close()
                            }
                        })
                    }
                    Text("Show / Hide Activities", fontFamily = Urbanist, fontWeight = FontWeight.Bold)
                    Text("Choose what appears in your calendar and plan.",  fontFamily = Urbanist, fontWeight = FontWeight.Normal)
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(1),
                        state = state.gridState,
                        modifier = Modifier.reorderable(state)
                    ) {
                        items(data, {it.id}) { item ->
                            ReorderableItem(state, key = item, defaultDraggingModifier = Modifier) { isDragging ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp)
                                        .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                                        .detectReorderAfterLongPress(state), // бордер
                                    shape = RoundedCornerShape(8.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White)
                                ) {
                                    Row(Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp), // внутренний padding от контента до бордера
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        Icon(painterResource(R.drawable.drag),"", tint = Color.Unspecified)
                                        Icon(painterResource(item.icon),"", tint = Color.Unspecified)
                                            Text(text = item.title, color = Color.Unspecified, fontFamily = Urbanist)
                                    }

                                }
                            }
                        }
                    }
                    Column(
                        Modifier
                            .fillMaxHeight()
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text("Navigation", fontFamily = Urbanist, fontWeight = FontWeight.Bold)
                        navItems.forEach {it->
                            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp).clickable{
                                draggedViewModel.changeColorNavItem(it.id)
                            }, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Icon(painterResource(it.icon), "", tint = if (it.selected) Color.Red else Color.Unspecified)
                                Text(it.text, color = if (it.selected) Color.Red else Color.Black, fontFamily = Urbanist)
                            }
                        }
                        Button(modifier = Modifier.fillMaxWidth(),
                            onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) {
                            Text("Ask Jessica")
                        }
                        Spacer(Modifier.height(2.dp))
                        Row {
                            Icon(painterResource(R.drawable.settingsdrawer), "")
                            Text("Settings")
                        }
                        Spacer(Modifier.height(2.dp))
                        Row {
                            Icon(painterResource(R.drawable.logoutdrawer), "")
                            Text("Logout")
                        }
                    }

                }
            }
        },
        drawerState = drawerState,
    ) {
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { sheetOpen=true},
                    containerColor = Color(0xFFE53935),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
                }
            },
            topBar = {
                TopAppBar(
                    title = {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Start,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "My Plan",
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = Urbanist,
                                    fontSize = 16.sp
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = currMonth,
                                    color = Color.Gray,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = Urbanist,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                drawerState.open()
                            }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        IconButton(onClick = { /* TODO: messages */ }) {
                            Icon(
                                painter = painterResource(R.drawable.messages),
                                contentDescription = "Messages",
                                tint = Color.Unspecified
                            )
                        }
                        IconButton(onClick = { /* TODO: workout */ }) {
                            Icon(
                                painterResource(R.drawable.workouttop),
                                contentDescription = "Workout",
                                tint = Color.Unspecified
                            )
                        }
                        IconButton(onClick = { /* TODO: statistics */ }) {
                            Icon(
                                painterResource(R.drawable.statistics),
                                contentDescription = "Statistics",
                                tint = Color.Unspecified
                            )
                        }
                        IconButton(onClick = { /* TODO: profile */ }) {
                            if (photoUrl != null) {
                                AsyncImage(
                                    model = photoUrl,
                                    contentDescription = "Profile photo",
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape),
                                    placeholder = painterResource(R.drawable.account_placeholder),
                                    error = painterResource(R.drawable.account_placeholder),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Icon(
                                    Icons.Default.AccountCircle,
                                    contentDescription = "Profile",
                                    modifier = Modifier.size(36.dp),
                                    tint = Color.Black
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            }
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(Color(0xFFF8F8F8))
            ) {
                // Toggle Row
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
                            .background(if (itemSelected == "Day") Color.White else Color.Transparent)
                            .clickable { itemSelected = "Day" },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Day",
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
                            .background(if (itemSelected == "Week") Color.White else Color.Transparent)
                            .clickable { itemSelected = "Week" },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Week",
                            color = Color.Black,
                            fontFamily = Urbanist,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                // Content
                Box(modifier = Modifier.fillMaxSize()) {
                    when (itemSelected) {
                        "Day" -> DayContentUI(
                            openStepsCategory = {openStepsCategory()}
                        )
                        "Week" -> WeekContentUI()
                    }
                }
            }
            if (sheetOpen){
                ModalBottomSheet(
                    onDismissRequest = {sheetOpen=false},
                    sheetState=sheetState,
                    containerColor = Color.White,
                    scrimColor = Color.Black.copy(0.32f)) {
                    BottomSheetContent(
                        onClose = { sheetOpen = false },
                        openAddWater = {openAddWaterUI()},
                        openAddWeightUI = {openAddWeightUI()},
                        openAddRecovery={openAddRecovery()},
                        openAddNutrition = {openAddNutrition()}
                    )
                }
            }
        }

    }
}


@Composable
fun BottomSheetContent(onClose: () -> Unit,openAddWater:()->Unit, openAddWeightUI:()-> Unit, openAddRecovery:()-> Unit, openAddNutrition:()->Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
    ) {
        // Header Row with close button
        Row(
            modifier = Modifier.fillMaxWidth()
                .wrapContentHeight(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Quick Add",
                fontFamily = Urbanist,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            IconButton(onClick = { onClose() }) {
                Icon(
                    painter = painterResource(R.drawable.cancel),
                    contentDescription = "Close",
                )
            }
        }
        Text(
            text = "Add activities to your plan",
            fontFamily = Urbanist,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TransparentOutlinedButton(onClick = {TODO()},0xFFEFF6FF, "Workout", R.drawable.workout)
                TransparentOutlinedButton(onClick ={openAddWater()},0xFFF1FDFE, "Water", R.drawable.water)
                TransparentOutlinedButton(onClick ={openAddRecovery()},0xFFF1F1FE, "Recovery", R.drawable.recovery)
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TransparentOutlinedButton(onClick ={openAddNutrition()},0xFFEEFEE2, "Nutrition", R.drawable.nutrition)
                TransparentOutlinedButton(onClick ={openAddWeightUI()},0xFFFEF1F8, "Weight", R.drawable.weight)
            }
        }
    }
}

@Composable
fun TransparentOutlinedButton(onClick: ()->Unit, colorLong: Long, text: String, icon: Int) {
    Button(
        onClick = {onClick()},
        modifier = Modifier.fillMaxWidth(),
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
            modifier = Modifier.fillMaxWidth()  // Заполняем ширину кнопки
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(Color(colorLong), shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = text,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.align(Alignment.CenterVertically) // чтобы текст был по центру по вертикали
            )
        }
    }
}

@Composable
fun Item(modifier: Modifier= Modifier, icon:Int, text: String, checked: Boolean){
    Card(
        modifier = modifier.fillMaxWidth(),
        border = BorderStroke(1.dp, color = Color.LightGray),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp) // чтобы элементы не прилипали
        ) {
            Icon(painterResource(icon), contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = text, modifier = Modifier.weight(1f))
            Checkbox(
                checked = checked,
                onCheckedChange = {}
            )
        }
    }
}
