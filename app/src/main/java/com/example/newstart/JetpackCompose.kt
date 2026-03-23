package com.example.newstart

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


//@Composable
//fun Column(modifier: Modifier = Modifier) {
////    var count by rememberSaveable { mutableStateOf(0) }
////
////    Column(
////        modifier = Modifier.fillMaxSize(),
////        horizontalAlignment = Alignment.CenterHorizontally,
////        verticalArrangement = Arrangement.Center
////    ) {
////        Text(text = "Count is $count", fontSize = 24.sp)
////        Button(onClick = { count++ }) {
////            Text(text = "Increment")
////        }
////    }
//
//    var isChecked by rememberSaveable { mutableStateOf(false) }
//
//    Row {
//
//        Checkbox(
//            checked = isChecked,
//            onCheckedChange = { isChecked = it }
//        )
//
//        Text(if(isChecked)"YAAYYY! Thank u to tick me, now your account balance is 0." else{"Please tick me"})
//    }
//
//}
//
//@Com posable
//@Preview(showSystemUi = true)
//fun ColumnPreview() {
//    Column()
//}

//@Composable
//fun GoodTextField(text: String, onTextChange: (String) -> Unit){
//
//    TextField(
//        value = text,
//        onValueChange = onTextChange,
//        label = { Text("Enter your name") }
//    )
//
//}
//
//@Composable
//fun ParentComposable(modifier: Modifier){
//
//
//    var text by rememberSaveable { mutableStateOf("") }
//
//    GoodTextField(text) {
//        text = it
//    }
//
//
//}
