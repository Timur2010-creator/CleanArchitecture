package com.example.cleanarchitecture.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.cleanarchitecture.domain.model.Count
import com.example.cleanarchitecture.domain.usecase.DecrementUseCase
import com.example.cleanarchitecture.domain.usecase.GetCountUseCase
import com.example.cleanarchitecture.domain.usecase.IncrementUseCase
import com.example.cleanarchitecture.domain.usecase.ResetUseCase

class MainViewModel(
    private val incrementUseCase: IncrementUseCase,
    private val decrementUseCase: DecrementUseCase,
    private val resetUseCase: ResetUseCase,
    private val getCountUseCase: GetCountUseCase,
): ViewModel() {

    private val _countData = MutableLiveData<Count>()
    val countData: LiveData<Count> = _countData

    init {
        getCount()
    }

    fun increment(){
        incrementUseCase()
        getCount()
    }
    fun decrement(){
        decrementUseCase()
        getCount()
    }
    fun reset(){
        resetUseCase()
        getCount()
    }
    fun getCount(){
        _countData.value = getCountUseCase()
    }
}