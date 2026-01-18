package com.example.cleanarchitecture.presentation

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cleanarchitecture.R
import com.example.cleanarchitecture.databinding.ActivityCountBinding
import com.example.cleanarchitecture.domain.model.TypeOfOperations
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {

    private val binding: ActivityCountBinding by lazy {
        ActivityCountBinding.inflate(layoutInflater)
    }

    private val viewModel: MainViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.btnPlus.setOnClickListener {
            viewModel.increment()
        }

        binding.btnMinus.setOnClickListener {
            viewModel.decrement()
        }

        binding.btnReset.setOnClickListener {
            viewModel.reset()
        }

        viewModel.countData.observe(this) { count ->
            binding.tvCounter.text = count.count.toString()

            binding.tvOperation.text = when (count.typeOfOperation) {
                TypeOfOperations.INCREMENT -> "Последняя операция: +"
                TypeOfOperations.DECREMENT -> "Последняя операция: -"
                TypeOfOperations.RESET -> "Последняя операция: reset"
                TypeOfOperations.NONE -> " "

            }
            binding.tvIncrementCount.text =
                "+ : ${count.countOfIncrement}"

            binding.tvDecrementCount.text =
                "- : ${count.countOfDecrement}"
        }
    }
}