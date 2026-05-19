package com.example.contactsaddressbook

import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

//Horace Vial
//Contacts Address Book
//05/18/2026
class ContactTwoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_two)
        val backButton = findViewById<Button>(R.id.buttonBack)
        backButton.setOnClickListener {
            finish()
        }
    }
}