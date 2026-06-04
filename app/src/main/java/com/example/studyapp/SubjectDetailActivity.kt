package com.example.studyapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.studyapp.databinding.ActivitySubjectDetailBinding

class SubjectDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySubjectDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubjectDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val subjectName = intent.getStringExtra("subject_name") ?: "Mobile App Development"
        val subjectIcon = intent.getStringExtra("subject_icon") ?: "📱"
        val subjectDesc = intent.getStringExtra("subject_desc") ?: "Android • Kotlin • XML"
        val progress = intent.getIntExtra("subject_progress", 65)

        binding.tvSubjectName.text = subjectName
        binding.tvSubjectIcon.text = subjectIcon
        binding.tvSubjectDesc.text = subjectDesc
        binding.progressBar.progress = progress
        binding.tvProgress.text = "$progress% Complete"

        binding.btnStartQuiz.setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
        }
    }
}