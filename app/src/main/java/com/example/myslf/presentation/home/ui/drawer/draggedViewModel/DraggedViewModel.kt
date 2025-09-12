package com.example.myslf.presentation.home.ui.drawer.draggedViewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.myslf.R
import com.example.myslf.presentation.home.ui.drawer.DragItem
import com.example.myslf.presentation.home.ui.drawer.nav.NavDrawerItem

class DraggedViewModel(): ViewModel() {
    var listItems = mutableStateListOf(DragItem(1,R.drawable.workout, "Workouts"),DragItem(2,R.drawable.weight, "Weight"),DragItem(3,R.drawable.nutrition, "Nutrition"),DragItem(4,R.drawable.steps, "Steps"),
        DragItem(5,R.drawable.water, "Water"),DragItem(6,R.drawable.recovery, "Recovery"))
    var navItems=mutableStateListOf(NavDrawerItem(1,R.drawable.dashboard,"Dashboard"),NavDrawerItem(2,R.drawable.calendarmin,"Calendar"),NavDrawerItem(3,R.drawable.workoutlibrary,"Workout Library"),NavDrawerItem(4,R.drawable.statisticsdrawer,"Statistics"),NavDrawerItem(5,R.drawable.profiledrawer,"Profile"))
    fun move(from:Int, to:Int){
        if (from==to) return
        val item=listItems.removeAt(from)
        listItems.add(to,item)
    }
    fun changeColorNavItem(id:Int){
        navItems.replaceAll{it->
            it.copy(selected =it.id==id)
        }
    }

}