package com.example.cleanarchitecture.domain.usecase

import com.example.cleanarchitecture.domain.repository.CountRepository

class DecrementUseCase(
    private val repository: CountRepository
) {
    operator fun invoke() = repository.decrement()
}