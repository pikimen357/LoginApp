package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.loginapp.databinding.ActivityRegisterBinding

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

            // Tambahkan OnClickListener untuk TextView login link
            tvLoginLink.setOnClickListener {
                val intentToLogin = Intent(this@Register, Login::class.java)
                startActivity(intentToLogin)
            }

            // Tambahkan efek underline saat ditekan
            tvLoginLink.setOnTouchListener { view, event ->
                when (event.action) {
                    android.view.MotionEvent.ACTION_DOWN -> {
                        tvLoginLink.paintFlags = tvLoginLink.paintFlags or android.graphics.Paint.UNDERLINE_TEXT_FLAG
                        tvLoginLink.alpha = 0.7f
                    }
                    android.view.MotionEvent.ACTION_UP, android.view.MotionEvent.ACTION_CANCEL -> {
                        tvLoginLink.paintFlags = tvLoginLink.paintFlags and android.graphics.Paint.UNDERLINE_TEXT_FLAG.inv()
                        tvLoginLink.alpha = 1.0f
                    }
                }
                false // Return false agar OnClickListener tetap berfungsi
            }
        }
    }
}