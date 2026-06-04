package com.example.studyapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.studyapp.databinding.ActivitySubjectsBinding

class SubjectsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySubjectsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubjectsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.cardMAD.setOnClickListener {
            openDetail("Mobile App Development", "📱", "Android • Kotlin • XML", 65)
        }
        binding.cardOOP.setOnClickListener {
            openDetail("Object Oriented Programming", "💻", "Java • Classes • Objects", 80)
        }
        binding.cardDSA.setOnClickListener {
            openDetail("Data Structures & Algorithms", "🔢", "Arrays • Trees • Graphs", 45)
        }

        // Bottom Navigation
        binding.bottomNavigation.selectedItemId = R.id.nav_subjects
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
                    true
                }
                R.id.nav_subjects -> true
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
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
                    true
                }
                else -> false
            }
        }
    }

    private fun openDetail(name: String, icon: String, desc: String, progress: Int) {
        val intent = Intent(this, SubjectDetailActivity::class.java)
        intent.putExtra("subject_name", name)
        intent.putExtra("subject_icon", icon)
        intent.putExtra("subject_desc", desc)
        intent.putExtra("subject_progress", progress)
        startActivity(intent)
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }
}