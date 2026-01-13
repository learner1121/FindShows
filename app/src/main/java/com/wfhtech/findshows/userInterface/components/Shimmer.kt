package com.wfhtech.findshows.userInterface.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Shimmer() {
    Column(modifier = Modifier.fillMaxSize()
        .padding(vertical = 16.dp)) {
        repeat(9) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(8.dp)
                    .background(Color.LightGray)
            )
        }
    }
}
@Composable
fun Shimmer2() {
    Column(modifier = Modifier.fillMaxSize()
        .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .padding(8.dp)
                    .background(Color.LightGray)
            )
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .height(100.dp)
            .background(Color.LightGray))

    }
}

