package com.example.cleanarchitecture.data.mapper

import com.example.cleanarchitecture.data.model.CountDto
import com.example.cleanarchitecture.domain.model.Count
import com.example.cleanarchitecture.domain.model.TypeOfOperations

fun CountDto.toDomain() = Count(
    count = count.orDefault(),
    countOfDecrement = countOfDecrement.orDefault(),
    countOfIncrement = countOfIncrement.orDefault(),
    typeOfOperation = TypeOfOperations.toTypeOfOperations(typeOfOperation)
)
fun Int?.orDefault() = this ?: 0