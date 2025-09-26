package com.example.tourly

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var imgProfile: ImageView
    private lateinit var tvWelcome: TextView
    private lateinit var tvUserName: TextView
    private lateinit var btnBell: ImageButton
    private lateinit var btnSettings: ImageButton
    private lateinit var acLocationSearch: AutoCompleteTextView
    private lateinit var btnDoctor: View
    private lateinit var btnSos: View
    private lateinit var navHome: ImageView
    private lateinit var navHospital: ImageView
    private lateinit var navProfile: ImageView
    private lateinit var navSettings: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Initialize views
        initializeViews()
        
        // Setup location search with dropdown
        setupLocationSearch()
        
        // Setup action buttons
        setupActionButtons()
        
        // Setup bottom navigation
        setupBottomNavigation()
    }

    private fun initializeViews() {
        imgProfile = findViewById(R.id.imgProfile)
        tvWelcome = findViewById(R.id.tvWelcome)
        tvUserName = findViewById(R.id.tvUserName)
        btnBell = findViewById(R.id.btnBell)
        btnSettings = findViewById(R.id.btnSettings)
        acLocationSearch = findViewById(R.id.acLocationSearch)
        btnDoctor = findViewById(R.id.btnDoctor)
        btnSos = findViewById(R.id.btnSos)
        navHome = findViewById(R.id.navHome)
        navHospital = findViewById(R.id.navHospital)
        navProfile = findViewById(R.id.navProfile)
        navSettings = findViewById(R.id.navSettings)
    }

    private fun setupLocationSearch() {
        // Define location options
        val locations = listOf("Galle", "Unawatuna", "Mirissa")
        
        // Create adapter for AutoCompleteTextView
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            locations
        )
        
        acLocationSearch.setAdapter(adapter)
        acLocationSearch.threshold = 1 // Show suggestions after 1 character
        
        // Show dropdown on touch
        acLocationSearch.setOnTouchListener { _, _ ->
            acLocationSearch.showDropDown()
            false
        }
        
        // Handle item selection
        acLocationSearch.setOnItemClickListener { _, _, position, _ ->
            val selectedLocation = locations[position]
            acLocationSearch.setText(selectedLocation)
            acLocationSearch.dismissDropDown()
        }
    }

    private fun setupActionButtons() {
        // Doctor button click listener
        btnDoctor.setOnClickListener {
            startActivity(Intent(this, com.example.tourly.ui.doctors.DoctorsActivity::class.java))
        }
        
        // SOS button click listener
        btnSos.setOnClickListener {
            startActivity(Intent(this, SosActivity::class.java))
        }

        // Bell button click listener
        btnBell.setOnClickListener {
            // TODO: Handle notification click
        }
        
        // Settings button click listener
        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    private fun setupBottomNavigation() {
        // Set home as selected by default
        navHome.isSelected = true
        
        // Handle navigation item clicks
        navHome.setOnClickListener {
            // Already in home screen
        }
        
        navHospital.setOnClickListener {
            startActivity(Intent(this, com.example.tourly.ui.hospitals.HospitalsActivity::class.java))
        }
        
        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        
        navSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }
}