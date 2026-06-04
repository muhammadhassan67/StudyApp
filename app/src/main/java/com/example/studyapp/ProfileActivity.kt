package com.example.studyapp

import android.app.AlertDialog
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.studyapp.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        sharedPreferences = getSharedPreferences("StudyAppPrefs", MODE_PRIVATE)
        val isDarkMode = sharedPreferences.getBoolean("dark_mode", false)
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Profile load karo
        loadProfile()

        // Edit button
        binding.btnEditProfile.setOnClickListener {
            showEditProfileDialog()
        }

        // Dark Mode Switch
        binding.switchDarkModeProfile.isChecked = isDarkMode
        binding.switchDarkModeProfile.setOnCheckedChangeListener { _, isChecked ->
            sharedPreferences.edit().putBoolean("dark_mode", isChecked).apply()
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
            recreate()
        }

        // Notifications
        val notifEnabled = sharedPreferences.getBoolean("notifications", true)
        binding.switchNotifications.isChecked = notifEnabled
        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            sharedPreferences.edit().putBoolean("notifications", isChecked).apply()
            if (isChecked) {
                Toast.makeText(this, "🔔 Notifications ON", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "🔕 Notifications OFF", Toast.LENGTH_SHORT).show()
            }
        }

        // About
        binding.cardAbout.setOnClickListener {
            Toast.makeText(this, "StudyApp v1.0 — MAD Project 2024", Toast.LENGTH_LONG).show()
        }

        // Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
                    true
                }
                R.id.nav_subjects -> {
                    startActivity(Intent(this, SubjectsActivity::class.java))
                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
                    true
                }
                R.id.nav_quiz -> {
                    startActivity(Intent(this, QuizActivity::class.java))
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
                    true
                }
                R.id.nav_notes -> {
                    startActivity(Intent(this, NotesActivity::class.java))
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
                    true
                }
                R.id.nav_profile -> true
                else -> false
            }
        }
    }

    private fun loadProfile() {
        val name = sharedPreferences.getString("student_name", "Apna Naam Likho") ?: "Apna Naam Likho"
        val roll = sharedPreferences.getString("roll_number", "BSCS-F21-001") ?: "BSCS-F21-001"

        binding.tvStudentName.text = name
        binding.tvRollNumber.text = "Roll No: $roll"
    }

    private fun showEditProfileDialog() {
        val savedName = sharedPreferences.getString("student_name", "") ?: ""
        val savedRoll = sharedPreferences.getString("roll_number", "") ?: ""
        val savedSemester = sharedPreferences.getString("semester", "") ?: ""

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(60, 40, 60, 20)
        }

        val etName = EditText(this).apply {
            hint = "Apna Naam"
            setText(savedName)
            textSize = 15f
        }
        val etRoll = EditText(this).apply {
            hint = "Roll Number"
            setText(savedRoll)
            textSize = 15f
        }
        val etSemester = EditText(this).apply {
            hint = "Semester"
            setText(savedSemester)
            textSize = 15f
        }

        layout.addView(etName)
        layout.addView(etRoll)
        layout.addView(etSemester)

        AlertDialog.Builder(this)
            .setTitle("✏️ Profile Edit Karein")
            .setView(layout)
            .setPositiveButton("💾 Save") { _, _ ->
                val name = etName.text.toString().trim()
                val roll = etRoll.text.toString().trim()
                val semester = etSemester.text.toString().trim()

                if (name.isEmpty()) {
                    Toast.makeText(this, "⚠️ Naam zaroori hai!", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                // SharedPreferences mein save karo
                sharedPreferences.edit()
                    .putString("student_name", name)
                    .putString("roll_number", roll)
                    .putString("semester", semester)
                    .apply()

                // Turant UI update karo
                binding.tvStudentName.text = name
                binding.tvRollNumber.text = "Roll No: $roll"

                Toast.makeText(this, "✅ Profile Save Ho Gayi!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }
}