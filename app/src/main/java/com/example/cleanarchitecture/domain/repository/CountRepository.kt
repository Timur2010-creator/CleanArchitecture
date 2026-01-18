package com.example.cleanarchitecture.domain.repository

import com.example.cleanarchitecture.domain.model.Count

interface CountRepository {
    fun increment()
    fun decrement()
    fun getCount(): Count
    fun reset()
}