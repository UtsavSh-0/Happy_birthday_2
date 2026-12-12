package com.example.happy_birthday_2

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class Score_View_Model: ViewModel(){
    var score by mutableStateOf(value = 0)
        private set
    fun increment(){
        score++
    }
    fun decrement(){
        score--
    }
}