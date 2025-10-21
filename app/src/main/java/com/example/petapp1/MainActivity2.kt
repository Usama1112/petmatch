package com.example.petapp1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import android.widget.Toast
import android.widget.ImageView
import android.content.Intent
import com.google.android.material.button.MaterialButton

class MainActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        // safer: get root view by id "main" and only set listener if it's not null
        val root: View? = findViewById(R.id.main)
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }

        // Market icon
        val imgMarket = findViewById<ImageView>(R.id.imgMarket)
        imgMarket.setOnClickListener {
            val intent = Intent(this, MainActivity3::class.java)
            startActivity(intent)
            Toast.makeText(this, "Market clicked!", Toast.LENGTH_SHORT).show()
        }

        // ViewProfile
        val btnProfile = findViewById<MaterialButton>(R.id.viewProfileButton)
        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // ViewAllPets
        val viewAllButtonpets = findViewById<MaterialButton>(R.id.viewAllButtonpets)
        viewAllButtonpets.setOnClickListener {
            startActivity(Intent(this, AllPetsActivity::class.java))
        }

        // ViewAllEvents
        val viewAllButtonEv = findViewById<MaterialButton>(R.id.viewAllButtonEv)
        viewAllButtonEv.setOnClickListener {
            startActivity(Intent(this, AllEventsActivity::class.java))
        }
    }
}
