package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.loginapp.databinding.ActivityRegisterBinding
//import kotlin.io.root

class Register : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    companion object{
        const val  EXTRA_USERNAME = "extra_username"
        const val  EXTRA_EMAIL = "extra_email"
        const val EXTRA_PHONE = "extra_phone"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding){
            btnRegister.setOnClickListener {

                val intentToMainActivity = Intent(this@Register,
                    MainActivity::class.java)

                intentToMainActivity.putExtra(EXTRA_USERNAME,
                    etUsername.text.toString())
                intentToMainActivity.putExtra(EXTRA_EMAIL,
                    etEmail.text.toString())
                intentToMainActivity.putExtra(EXTRA_PHONE,
                    etPhone.text.toString())

                startActivity(intentToMainActivity)

            }
        }


    }
}