package com.example.cleanarchitecture.data.repository

import com.example.cleanarchitecture.data.data_source.CountDataSource
import com.example.cleanarchitecture.data.mapper.toDomain
import com.example.cleanarchitecture.domain.model.Count
import com.example.cleanarchitecture.domain.repository.CountRepository

class CountRepositoryImpl(
    private val countApi: CountDataSource
) : CountRepository {
    override fun increment() {
        countApi.increment()
    }

    override fun decrement() {
        countApi.decrement()
    }

    override fun getCount(): Count {
        return countApi.getCount().toDomain()
    }

    override fun reset() {
        countApi.reset()
    }

}