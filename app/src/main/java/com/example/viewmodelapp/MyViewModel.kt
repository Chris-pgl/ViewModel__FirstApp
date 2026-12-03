package com.example.viewmodelapp

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MyViewModel: ViewModel() {


    //var count: Int = 0
    /**
     * MutableLiveData è una classe che estende LiveData,
     * che aggiorna automaticamente i suoi dati quando i dati cambiano.
     */
    var count: MutableLiveData<Int> = MutableLiveData()

    fun increaseCount() {
        //count++
        var currentCount = count.value ?: 0
        count.value = currentCount + 1
    }

    fun getUpdatedCount(): Int {
        //return count
        return count.value ?: 0
    }

}