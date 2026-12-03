package com.example.viewmodelapp

import androidx.lifecycle.ViewModel

class MyViewModel: ViewModel() {


    var count: Int = 0

    fun increaseCount() {
        count++
    }

    fun getUpdatedCount(): Int {
        return count
    }

}