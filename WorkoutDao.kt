package com.example.workoutplanner.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutDao {
    
    // Exercise operations
    @Insert
    suspend fun insertExercise(exercise: Exercise)
    
    @Query("SELECT * FROM exercises ORDER BY name")
    fun getAllExercises(): Flow<List<Exercise>>
    
    @Query("SELECT * FROM exercises WHERE id = :id")
    suspend fun getExerciseById(id: Int): Exercise?
    
    // WorkoutDay operations
    @Insert
    suspend fun insertWorkoutDay(workoutDay: WorkoutDay)
    
    @Update
    suspend fun updateWorkoutDay(workoutDay: WorkoutDay)
    
    @Query("SELECT * FROM workout_days WHERE date = :date")
    suspend fun getWorkoutDay(date: String): WorkoutDay?
    
    @Query("SELECT * FROM workout_days ORDER BY date")
    fun getAllWorkoutDays(): Flow<List<WorkoutDay>>
    
    @Query("DELETE FROM workout_days")
    suspend fun deleteAllWorkoutDays()
    
    @Query("DELETE FROM exercises")
    suspend fun deleteAllExercises()
    
    @Query("SELECT * FROM exercises WHERE id IN (:ids)")
    suspend fun getExercisesByIds(ids: List<Int>): List<Exercise>
}
