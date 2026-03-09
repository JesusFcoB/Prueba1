package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.DetailBinding


class Detail : AppCompatActivity() {
    lateinit var binding: DetailBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DetailBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val mensaje = intent.getStringExtra("mensaje")
        binding.txtMensaje.text = mensaje
    }
}