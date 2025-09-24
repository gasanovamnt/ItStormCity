package com.example.it_storm_city.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.it_storm_city.R
import androidx.compose.ui.res.colorResource
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip



@Preview
@Composable
fun NavPreview(){
    Navigation(navController = rememberNavController())
}
@Composable
fun Navigation(navController: NavController){
    NavigationBar(
        containerColor = Color.Black,
        contentColor = Color.White

    ) {
        val backStackEntry = navController.currentBackStackEntryAsState().value
        val currentRoute = backStackEntry?.destination?.route

        val weatherRoute = "Погода"
        val newsRoute = "Новости"
        val favRoute = "Избранное"

        val weatherSelected = currentRoute == weatherRoute
        val newsSelected = currentRoute == newsRoute
        val favSelected = currentRoute == favRoute

        NavigationBarItem(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(3.6.dp))
                .background(if (weatherSelected) colorResource(id = R.color.selected_nav_color).copy(alpha = 0.2f) else Color.Transparent)
                .border(BorderStroke(0.6.dp, Color.White), RoundedCornerShape(3.6.dp)),
            selected = weatherSelected,
            onClick = {navController.navigate(weatherRoute)},
            icon = { Icon(painterResource(id = R.drawable.ic_weather), contentDescription = null) },
            label = { Text("Погода") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.selected_nav_color),
                selectedTextColor = colorResource(id = R.color.selected_nav_color),
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color.Transparent
            ),
            alwaysShowLabel = true
        )
        NavigationBarItem(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(3.6.dp))
                .background(if (newsSelected) colorResource(id = R.color.selected_nav_color).copy(alpha = 0.2f) else Color.Transparent)
                .border(BorderStroke(0.6.dp, Color.White), RoundedCornerShape(3.6.dp)),
            selected = newsSelected,
            onClick = {navController.navigate(newsRoute)},
            icon = { Icon(painterResource(id = R.drawable.ic_fiber_new), contentDescription = null) },
            label = { Text("Новости") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.selected_nav_color),
                selectedTextColor = colorResource(id = R.color.selected_nav_color),
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color.Transparent
            ),
            alwaysShowLabel = true
        )
        NavigationBarItem(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(3.6.dp))
                .background(if (favSelected) colorResource(id = R.color.selected_nav_color).copy(alpha = 0.2f) else Color.Transparent)
                .border(BorderStroke(0.6.dp, Color.White), RoundedCornerShape(3.6.dp)),
            selected = favSelected,
            onClick = {navController.navigate(favRoute)},
            icon = { Icon(painterResource(id = R.drawable.ic_heart), contentDescription = null) },
            label = { Text("Избранное") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.selected_nav_color),
                selectedTextColor = colorResource(id = R.color.selected_nav_color),
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color.Transparent
            ),
            alwaysShowLabel = true
        )
    }
}