package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.loginapp.Register.Companion.EXTRA_USERNAME
import com.example.loginapp.databinding.ActivityLoginBinding
import com.example.loginapp.databinding.ActivityRegisterBinding

class Login : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding){

            btnLogin.setOnClickListener {
                val intentToMainActivity = Intent(this@Login, MainActivity::class.java)

                intentToMainActivity.putExtra(EXTRA_USERNAME,
                    etUsername.text.toString())

                startActivity(intentToMainActivity)
            }

            tvRegisterLink.setOnClickListener {
                val  intentToRegister = Intent(this@Login, Register::class.java)
                startActivity(intentToRegister)
            }
        }

    }
}