package com.example.workoutplanner.ui

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.workoutplanner.R
import com.example.workoutplanner.data.AppDatabase
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class DayDetailActivity : AppCompatActivity() {
    
    private lateinit var tvDayDate: TextView
    private lateinit var tvWorkoutStats: TextView
    private lateinit var emptyState: LinearLayout
    private lateinit var btnAddToDay: Button
    private lateinit var btnStartWorkout: Button
    private lateinit var btnAssignExercises: Button
    
    private var selectedDate = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_day_detail)
        
        // Get selected date from intent
        selectedDate = intent.getStringExtra("SELECTED_DATE") ?: LocalDate.now().toString()
        
        // Initialize UI components
        tvDayDate = findViewById(R.id.tvDayDate)
        tvWorkoutStats = findViewById(R.id.tvWorkoutStats)
        emptyState = findViewById(R.id.emptyState)
        btnAddToDay = findViewById(R.id.btnAddToDay)
        btnStartWorkout = findViewById(R.id.btnStartWorkout)
        btnAssignExercises = findViewById(R.id.btnAssignExercises)
        
        // Format date for display
        val date = LocalDate.parse(selectedDate)
        val formattedDate = date.format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy"))
        tvDayDate.text = formattedDate
        
        // Button click listeners
        btnAddToDay.setOnClickListener {
            showToast("Add exercises feature coming soon!")
        }
        
        btnStartWorkout.setOnClickListener {
            showToast("Start workout feature coming soon!")
        }
        
        btnAssignExercises.setOnClickListener {
            showToast("Assign exercises feature coming soon!")
        }
        
        // Load exercises for this day
        loadExercisesForDay()
    }
    
    private fun loadExercisesForDay() {
        lifecycleScope.launch {
            val database = AppDatabase.getDatabase(applicationContext)
            val workoutDao = database.workoutDao()
            
            // Get workout day for selected date
            val workoutDay = workoutDao.getWorkoutDay(selectedDate)
            
            if (workoutDay == null || workoutDay.exerciseIds.isEmpty()) {
                // No exercises for this day
                showEmptyState()
                tvWorkoutStats.text = "0 exercises • 0 minutes"
            } else {
                // Has exercises
                val exerciseIds = workoutDay.exerciseIds
                val exercises = workoutDao.getExercisesByIds(exerciseIds)
                
                val totalExercises = exercises.size
                val totalMinutes = exercises.sumOf { it.durationSeconds } / 60
                
                tvWorkoutStats.text = "$totalExercises exercises • $totalMinutes minutes"
                emptyState.visibility = android.view.View.GONE
                btnStartWorkout.isEnabled = true
            }
        }
    }
    
    private fun showEmptyState() {
        emptyState.visibility = android.view.View.VISIBLE
        btnStartWorkout.isEnabled = false
    }
    
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
