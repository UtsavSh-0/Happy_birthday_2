package com.example.happy_birthday_2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import com.example.happy_birthday_2.ui.theme.Happy_birthday_2Theme

//change in android manifest file
class SecondActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Happy_birthday_2Theme {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center

                ) {
                    Text(text = "This is the second activity")
                    Button(onClick = {
                        val intent= Intent(this@SecondActivity, MainActivity::class.java)
                        startActivity(intent)
                    }) {
                        Text(text = "Go back to main activitu")
                    }
                }
            }
        }
    }
}