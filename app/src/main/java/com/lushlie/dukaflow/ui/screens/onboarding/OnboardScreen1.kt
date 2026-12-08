package com.lushlie.dukaflow.ui.screens.onboarding

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun OnboardScreen1(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize()
    ){

    }

}

@Preview(showBackground = true)
@Composable
fun OnboardScreen1Preview(){

    OnboardScreen1(rememberNavController())
}