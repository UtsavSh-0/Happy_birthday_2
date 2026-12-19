package com.example.happy_birthday_2

import android.content.Context
import android.provider.Settings.System.putString
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.edit

@Composable
fun SharedPreferences(context: Context) {
    var username by remember{ mutableStateOf("") }
    var password by remember{ mutableStateOf("")}
    var savedData by remember {mutableStateOf("")}

    Column(modifier = Modifier.fillMaxSize(),horizontalAlignment = Alignment.CenterHorizontally,verticalArrangement = Arrangement.Center) {
        Image(
            painter=painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "LOGO"
        )
        TextField(
            value=username,
            onValueChange = {username=it},
            label={Text(text="username")}
        )
        TextField(
            value=password,
            onValueChange = {password=it},
            label={Text(text="password")}
        )
        Button(onClick = {
            val sharedPref=context.getSharedPreferences("MyPref",Context.MODE_PRIVATE)
            sharedPref.edit{
                putString("username",username)
                putString("password",password)
            }

        }){
            Text(text="Save data")
        }
        Button(onClick = {
            savedData=" "


        }){
            Text(text="Hide data")
        }
        Button(onClick = {
            val sharedPref=context.getSharedPreferences("MyPref",Context.MODE_PRIVATE)
            sharedPref.edit{
                clear()
            }

        }){
            Text(text="Clear data")
        }
        Button(onClick = {
            val sharedPref=context.getSharedPreferences("MyPref",Context.MODE_PRIVATE)
//            sharedPref.edit{
//                putString("username",username)
//                putString("password",password)
//            }
            val savedusername=sharedPref.getString("username","no_user_name")
            val savedpassword=sharedPref.getString("password","No_password_entered")

            savedData="Username: $savedusername\nPassword: $savedpassword"
        }){
               Text(text="Show data")
        }
        if(savedData.isNotEmpty()){
            Text(text=savedData)
        }
    }
}