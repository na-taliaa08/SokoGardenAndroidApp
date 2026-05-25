package com.example.sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        variables to store user inputs
        val user_email = findViewById<EditText>(R.id.email)
        val user_password = findViewById<EditText>(R.id.password)
        val signin_button = findViewById<Button>(R.id.signin)

//        set the onclick listener on the button
        signin_button.setOnClickListener {
            // Set the API end point
            val api = "https://natalia08.alwaysdata.net/api/signin"

            // add user inputs from the EditText to RequestParams that is email and password
            val data = RequestParams()
            data.put("email", user_email.text.toString().trim())
            data.put("passwd", user_password.text.toString().trim())

            // access the API helpers
            val helper = ApiHelper(applicationContext)
            helper.post_login(api, data)
        }
    }

}