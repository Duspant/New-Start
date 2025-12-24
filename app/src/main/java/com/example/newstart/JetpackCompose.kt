package com.example.newstart

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

//@Composable
//fun Counter() {
//
//    var count by remember { mutableStateOf(0) }
//
//    Button(onClick = {count++}) {
//        Text(text = "I've been clicked $count times")
//    }
//
//}

@Composable
fun Counter2() {

    var count2 by remember { mutableStateOf(0) }

    Text("$count2", modifier = Modifier.padding(16.dp))

    Button(onClick = {count2++}, modifier = Modifier.padding(33.dp)) {
        Text(text = "Click me for an surprise!!!")
    }
}
