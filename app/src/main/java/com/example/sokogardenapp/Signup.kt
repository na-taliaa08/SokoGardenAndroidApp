package com.example.sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {v, insets ->
            val systembars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systembars.left, systembars.top, systembars.right, systembars.bottom)
            insets
        }

//        variables to be used to store user inputs
        val username = findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val phone = findViewById<EditText>(R.id.phone_number)

        val signup_button = findViewById<Button>(R.id.signup)

//        what happens when the button "signup" is clicked
        signup_button.setOnClickListener {
            val api = "https://natalia08.alwaysdata.net/api/signup"
            val data = RequestParams()

//            add the data for submission
            data.put("username", username.text.toString().trim())
            data.put("email", email.text.toString().trim())
            data.put("passwd", password.text.toString().trim())
            data.put("phone", phone.text.toString().trim())

//            API helper to assist in the submission process

            val apihelper = ApiHelper(applicationContext)
            apihelper.post(api, data)

        }
    }
}