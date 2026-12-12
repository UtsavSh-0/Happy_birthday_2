package com.example.happy_birthday_2

import android.R.attr.text
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.happy_birthday_2.ui.theme.Happy_birthday_2Theme


class MainActivity : ComponentActivity() {
    private val viewModel:Score_View_Model by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        println("onCreate called!")
        enableEdgeToEdge()
        setContent {
            Happy_birthday_2Theme {
                counterapp(viewModel )

            }
        }
    }
    override fun onStart(){
        super.onStart()
        println("onStart() called")
    }
    override fun onResume(){
        super.onResume()
        println("onResume() called")
    }
    override fun onPause(){
        super.onPause()
        println("onPause() called")
    }
    override fun onStop(){
        super.onStop()
        println("onStop() called")
    }
    override fun onRestart(){
        super.onRestart()
        println("onRestart called")
    }
    override fun onDestroy(){
        super.onDestroy()
        println("onDestroy() called")
    }
}

