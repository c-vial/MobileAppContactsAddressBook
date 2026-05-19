package com.example.contactsaddressbook

import android.content.Intent
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

//Horace Vial
//Contacts Address Book
//05/18/2026
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val contactOneButton = findViewById<Button>(R.id.buttonContactOne)
        contactOneButton.setOnClickListener {
            startActivity(Intent(this, ContactOneActivity::class.java))
        }

        val contactTwoButton = findViewById<Button>(R.id.buttonContactTwo)
        contactTwoButton.setOnClickListener {
            startActivity(Intent(this, ContactTwoActivity::class.java))
        }
    }
}