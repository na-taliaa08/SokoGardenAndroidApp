package com.example.sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding
import com.loopj.android.http.RequestParams

class PaymentActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // retrieve/ receive extra data the product_name and product_cost
        // this data is going to be passed via intent
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)

        // find the name and cost from the views that is TextView
        val txtName : TextView = findViewById(R.id.txtProductName)
        val txtCost : TextView = findViewById(R.id.txtProductCost)

        // update the views
        txtName.text = name
        txtCost.text = "Ksh $cost"

        // find the pay button
        val btnPay : Button = findViewById(R.id.pay)

        // find the phone number
        val editPhone : EditText = findViewById(R.id.phone)

        // set the onClick listener
        btnPay.setOnClickListener {
            // set the api endpoint
            val api = "https://natalia08.alwaysdata.net/api/mpesa_payment"

            // get the phone number
            val phone = editPhone.text.toString().trim()

            // create data using RequestParams, put phone number and cost as key value pairs
            val data = RequestParams()
            data.put("amount", cost)
            data.put("phone", phone)

            // access the ApiHelper
            val helper = ApiHelper(applicationContext)

            // post the data to api endpoint
            helper.post(api, data)
        }
    }
}