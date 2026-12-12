package com.example.happy_birthday_2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun counterapp(viewModel: Score_View_Model) {
    var score by rememberSaveable{ mutableStateOf(value=0)}
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ){
        Text(text="Score: ${viewModel.score}", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Button(onClick = {viewModel.increment()}, modifier = Modifier.fillMaxWidth()) {
            Text(text="Increase")
        }
        Button(onClick = {viewModel.decrement()},modifier = Modifier.fillMaxWidth()) {
            Text(text="Decrease")
        }
    }
}