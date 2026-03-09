package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lateinit var binding: ActivityMainBinding


            binding = ActivityMainBinding.inflate(layoutInflater)

            setContentView(binding.root)


        binding.btnNavigation.setOnClickListener{
            val intent = Intent(this, Detail::class.java)
            intent.putExtra("mensaje", "Hola desde activity main")
            startActivity(intent)

        }

    }
}