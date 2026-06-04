package com.example.studyapp

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.studyapp.databinding.ActivityQuizBinding

class QuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizBinding

    private val questions = listOf(
        Triple("What is the full form of MAD?",
            listOf("Mobile App Development", "Modern Android Design", "Multi Activity Design", "Mobile Application Design"), 0),
        Triple("Which language is used in Android development?",
            listOf("Swift", "Kotlin", "Python", "Ruby"), 1),
        Triple("What is an Activity in Android?",
            listOf("A Database", "A single screen with UI", "A background service", "A layout file"), 1),
        Triple("Which file defines app permissions?",
            listOf("build.gradle", "MainActivity.kt", "AndroidManifest.xml", "strings.xml"), 2),
        Triple("What is an Intent used for?",
            listOf("Design UI", "Store data", "Navigate between Activities", "Handle errors"), 2)
    )

    private var currentQuestion = 0
    private var score = 0
    private var answered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadQuestion()

        binding.optionA.setOnClickListener { checkAnswer(0) }
        binding.optionB.setOnClickListener { checkAnswer(1) }
        binding.optionC.setOnClickListener { checkAnswer(2) }
        binding.optionD.setOnClickListener { checkAnswer(3) }

        binding.btnNext.setOnClickListener {
            if (!answered) {
                Toast.makeText(this, "Please select an answer first!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (currentQuestion < questions.size - 1) {
                currentQuestion++
                answered = false
                loadQuestion()
            } else {
                Toast.makeText(this, "🎉 Quiz Complete! Score: $score/${questions.size}", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }

    private fun loadQuestion() {
        val q = questions[currentQuestion]
        binding.tvQuestion.text = q.first

        val optionViews = listOf(
            binding.optionA.getChildAt(0) as TextView,
            binding.optionB.getChildAt(0) as TextView,
            binding.optionC.getChildAt(0) as TextView,
            binding.optionD.getChildAt(0) as TextView
        )

        val labels = listOf("A", "B", "C", "D")
        optionViews.forEachIndexed { index, tv ->
            tv.text = "${labels[index]})  ${q.second[index]}"
            tv.setBackgroundColor(Color.WHITE)
        }

        // Reset card backgrounds
        binding.optionA.setCardBackgroundColor(Color.WHITE)
        binding.optionB.setCardBackgroundColor(Color.WHITE)
        binding.optionC.setCardBackgroundColor(Color.WHITE)
        binding.optionD.setCardBackgroundColor(Color.WHITE)

        val progress = ((currentQuestion + 1).toFloat() / questions.size * 100).toInt()
        binding.tvQuestion.text = q.first

        // Update question counter in card - we'll use tvQuestion's parent
        binding.btnNext.text = if (currentQuestion == questions.size - 1) "Finish Quiz ✅" else "Next Question →"
    }

    private fun checkAnswer(selected: Int) {
        if (answered) return
        answered = true

        val correct = questions[currentQuestion].third
        val cards = listOf(binding.optionA, binding.optionB, binding.optionC, binding.optionD)

        if (selected == correct) {
            cards[selected].setCardBackgroundColor(Color.parseColor("#C8E6C9"))
            score++
            Toast.makeText(this, "✅ Correct!", Toast.LENGTH_SHORT).show()
        } else {
            cards[selected].setCardBackgroundColor(Color.parseColor("#FFCDD2"))
            cards[correct].setCardBackgroundColor(Color.parseColor("#C8E6C9"))
            Toast.makeText(this, "❌ Wrong! Correct: ${questions[currentQuestion].second[correct]}", Toast.LENGTH_SHORT).show()
        }
    }
}