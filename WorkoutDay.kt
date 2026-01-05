package com.example.workoutplanner.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_days")
data class WorkoutDay(
    @PrimaryKey
    val date: String, // Format: "2024-12-01"
    val workoutType: String, // "treino1", "treino2", "cardio", "rest"
    val exerciseIds: List<Int> = emptyList(),
    val notes: String = ""
)
