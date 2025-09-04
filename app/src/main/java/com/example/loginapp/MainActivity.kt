package com.example.loginapp

import android.app.Activity
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.loginapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

//    companion object {
//        const val EXTRA_USERNAME = "extra_username"
//    }

    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()){
            result -> if (result.resultCode == Activity.RESULT_OK){
                val data = result.data

                val username = data?.getStringExtra(Register.EXTRA_USERNAME)
                val email = data?.getStringExtra(Register.EXTRA_EMAIL)
                val phone = data?.getStringExtra(Register.EXTRA_PHONE)

                binding.tvUsername.text = "$username"
                binding.tvEmail.text = "$email"
                binding.tvPhone.text = "$phone"
            }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding  = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

         val username = intent.getStringExtra(Register.EXTRA_USERNAME)
         val email = intent.getStringExtra(Register.EXTRA_EMAIL)
         val phone = intent.getStringExtra(Register.EXTRA_PHONE)

        with(binding){
            tvUsername.text = username
            tvEmail.text = email
            tvPhone.text = phone
        }

    }
}