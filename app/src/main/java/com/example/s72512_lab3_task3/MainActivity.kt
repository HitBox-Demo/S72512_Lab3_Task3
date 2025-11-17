package com.example.s72512_lab3_task3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.SeekBar // Imported for SeekBar listener
import com.example.s72512_lab3_task3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    // Binding object
    private lateinit var binding: ActivityMainBinding

    // State variables
    private var currentName: String = ""
    private var isGreetingEnabled: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate layout using Data Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupListeners()
    }

    private fun setupListeners() {
        // 1. Text change listener on EditText
        binding.edtName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentName = s?.toString()?.trim() ?: ""
                updateGreeting()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // 2. Checked change listener on Switch
        binding.switchEnable.setOnCheckedChangeListener { _, isChecked ->
            isGreetingEnabled = isChecked
            updateStatusText()
            updateGreeting()
        }

        // EXERCISE 1: Shout Mode Listener [cite: 325, 326]
        binding.checkShout.setOnCheckedChangeListener { _, isChecked ->
            updateGreeting() // Re-trigger update to apply uppercase logic
        }

        // EXERCISE 2: SeekBar Listener [cite: 341-352]
        binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // If progress < 12, set size to 12, else use progress value
                val size = if (progress < 12) 12f else progress.toFloat()

                // Apply the computed size
                binding.txtGreeting.textSize = size
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                // Leave empty as per instructions [cite: 352]
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                // Leave empty as per instructions [cite: 352]
            }
        })
    }

    private fun updateStatusText() {
        if (isGreetingEnabled) {
            binding.txtStatus.text = "Greeting is enabled."
        } else {
            binding.txtStatus.text = "Greeting is disabled."
        }
    }

    private fun updateGreeting() {
        if (isGreetingEnabled && currentName.isNotEmpty()) {
            // Logic modified for Exercise 1 (Shout Mode)
            var message = "Hello, $currentName!"

            // Check if "Shout Mode" is checked via binding
            if (binding.checkShout.isChecked) {
                message = message.uppercase() // Convert to uppercase [cite: 326]
            }

            binding.txtGreeting.text = message
        } else if (isGreetingEnabled && currentName.isEmpty()) {
            binding.txtGreeting.text = "Please type your name."
        } else {
            binding.txtGreeting.text = ""
        }
    }
}