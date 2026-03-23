package com.example.newstart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.Modifier
import com.example.newstart.ui.theme.NewStartTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            NewStartTheme {

                //Counter()
                //Counter2()
//                ParentComposable(modifier = Modifier)
            }
        }
    }
}
