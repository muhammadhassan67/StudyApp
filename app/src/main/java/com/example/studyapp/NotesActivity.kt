package com.example.studyapp

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.studyapp.databinding.ActivityNotesBinding

class NotesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNotesBinding
    private val notesList = mutableListOf<Pair<String, String>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNotesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSaveNote.setOnClickListener {
            val title = binding.etNoteTitle.text.toString().trim()
            val content = binding.etNoteContent.text.toString().trim()
            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "⚠️ Please fill all fields!", Toast.LENGTH_SHORT).show()
            } else {
                notesList.add(Pair(title, content))
                addNoteCard(title, content)
                binding.etNoteTitle.text?.clear()
                binding.etNoteContent.text?.clear()
                Toast.makeText(this, "✅ Note Saved!", Toast.LENGTH_SHORT).show()
            }
        }

        // Bottom Navigation
        binding.bottomNavigation.selectedItemId = R.id.nav_notes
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
                R.id.nav_notes -> true
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
                    true
                }
                else -> false
            }
        }
    }

    private fun addNoteCard(title: String, content: String) {
        val cardView = CardView(this).apply {
            radius = 24f
            cardElevation = 8f
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 24)
            layoutParams = params
        }

        val innerLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 32, 40, 32)
            setBackgroundColor(resources.getColor(R.color.light_yellow, null))
        }

        val tvTitle = TextView(this).apply {
            text = "📌 $title"
            textSize = 16f
            setTextColor(resources.getColor(R.color.golden_dark, null))
            setTypeface(null, Typeface.BOLD)
        }

        val tvContent = TextView(this).apply {
            text = content
            textSize = 13f
            setTextColor(resources.getColor(R.color.text_light, null))
            setPadding(0, 12, 0, 0)
        }

        val tvDate = TextView(this).apply {
            text = "📅 Just now"
            textSize = 11f
            setTextColor(resources.getColor(R.color.text_light, null))
            setPadding(0, 12, 0, 0)
        }

        innerLayout.addView(tvTitle)
        innerLayout.addView(tvContent)
        innerLayout.addView(tvDate)
        cardView.addView(innerLayout)
        binding.notesContainer.addView(cardView)
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }
}