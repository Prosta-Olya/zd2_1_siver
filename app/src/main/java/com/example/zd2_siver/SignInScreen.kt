package com.example.zd2_siver

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignInScreen : AppCompatActivity() {

    private lateinit var emailEt: EditText
    private lateinit var passwordEt: EditText
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)

        val savedEmail = prefs.getString("email", null)
        val savedPassword = prefs.getString("password", null)
        if (!savedEmail.isNullOrEmpty() && !savedPassword.isNullOrEmpty()) {
            val intent = Intent(this, MainScreen::class.java)
            startActivity(intent)
            finish()
            return
        }

        setContentView(R.layout.activity_sign_in_screen)
        emailEt = findViewById(R.id.Email)
        passwordEt = findViewById(R.id.Password)
    }

    fun enter(view: View) {
        clickButton()
    }

    private fun clickButton() {
        val email = emailEt.text.toString().trim()
        val password = passwordEt.text.toString().trim()

        if (Validate(email, password)) {
            val savedPassword = prefs.getString("email:$email", null)
            if (savedPassword != null) {
                if (savedPassword == password) {
                    proceedToMain()
                } else {
                    passwordEt.error = "Неверный пароль для этого email"
                    return
                }
            } else {

                with(prefs.edit()) {
                    putString("email:$email", password)
                    apply()
                }
                proceedToMain()
            }
        }
    }

    private fun proceedToMain() {
        val intent = Intent(this, MainScreen::class.java)
        startActivity(intent)
        finish()
    }

    private fun Validate(email: String, password: String): Boolean {
        var isValid = true

        if (email.isEmpty()) {
            emailEt.error = "Введите E-mail"
            isValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEt.error = "Некорректный E-mail"
            isValid = false
        } else {
            emailEt.error = null
        }

        if (password.isEmpty()) {
            passwordEt.error = "Введите пароль"
            isValid = false
        } else if (password.length < 8) {
            passwordEt.error = "Пароль должен содержать минимум 8 символов"
            isValid = false
        } else {
            passwordEt.error = null
        }

        return isValid
    }
}