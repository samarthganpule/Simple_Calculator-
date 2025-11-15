package com.example.calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.calculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var currentInput = ""
    private var operator = ""
    private var firstValue = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNumberButtons()
        setupOperatorButtons()
        setupSpecialButtons()
    }

    private fun setupNumberButtons() {
        val numberButtons = listOf(
            binding.btn0, binding.btn1, binding.btn2, binding.btn3,
            binding.btn4, binding.btn5, binding.btn6, binding.btn7,
            binding.btn8, binding.btn9
        )

        numberButtons.forEach { button ->
            button.setOnClickListener {
                onNumberClick((it as Button).text.toString())
            }
        }

        binding.btnDot.setOnClickListener { onDotClick() }
    }

    private fun setupOperatorButtons() {
        binding.btnAdd.setOnClickListener { onOperatorClick("+") }
        binding.btnSubtract.setOnClickListener { onOperatorClick("-") }
        binding.btnMultiply.setOnClickListener { onOperatorClick("×") }
        binding.btnDivide.setOnClickListener { onOperatorClick("÷") }
        binding.btnEquals.setOnClickListener { onEqualsClick() }
    }

    private fun setupSpecialButtons() {
        binding.btnClear.setOnClickListener { onClearClick() }
        binding.btnDelete.setOnClickListener { onDeleteClick() }
    }

    private fun onNumberClick(number: String) {
        if (isNewOperation) {
            currentInput = number
            isNewOperation = false
        } else {
            currentInput += number
        }
        updateDisplay()
    }

    private fun onDotClick() {
        if (isNewOperation) {
            currentInput = "0."
            isNewOperation = false
        } else if (!currentInput.contains(".")) {
            currentInput += "."
        }
        updateDisplay()
    }

    private fun onOperatorClick(op: String) {
        if (currentInput.isNotEmpty()) {
            if (operator.isNotEmpty()) {
                onEqualsClick()
            }
            firstValue = currentInput.toDoubleOrNull() ?: 0.0
            operator = op
            isNewOperation = true
        }
    }

    private fun onEqualsClick() {
        if (operator.isNotEmpty() && currentInput.isNotEmpty()) {
            val secondValue = currentInput.toDoubleOrNull() ?: 0.0
            val result = when (operator) {
                "+" -> firstValue + secondValue
                "-" -> firstValue - secondValue
                "×" -> firstValue * secondValue
                "÷" -> if (secondValue != 0.0) firstValue / secondValue else 0.0
                else -> 0.0
            }
            
            currentInput = if (result % 1.0 == 0.0) {
                result.toInt().toString()
            } else {
                result.toString()
            }
            
            operator = ""
            isNewOperation = true
            updateDisplay()
        }
    }

    private fun onClearClick() {
        currentInput = ""
        operator = ""
        firstValue = 0.0
        isNewOperation = true
        updateDisplay()
    }

    private fun onDeleteClick() {
        if (currentInput.isNotEmpty()) {
            currentInput = currentInput.dropLast(1)
            updateDisplay()
        }
    }

    private fun updateDisplay() {
        binding.tvDisplay.text = if (currentInput.isEmpty()) "0" else currentInput
    }
}
