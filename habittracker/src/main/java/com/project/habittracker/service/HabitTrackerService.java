package com.project.habittracker.service;

import java.util.List;

import com.project.habittracker.model.HabitTracker;

public interface HabitTrackerService {
	
	
	//Create a Habit
	public abstract HabitTracker createHabit(HabitTracker habitTracker);
	
	//Read the All Habits
	public abstract List<HabitTracker> getAllHabits();
	
	//Read the Habit by ID
	HabitTracker getHabit(Long habitId);
	
	//Read the Habit by category
	List<HabitTracker> getHabit(String category);
	
	//Update Habit
	HabitTracker updateHabit(HabitTracker habitTracker,Long habitId);
	
	//Delete Habit
	public abstract void deleteHabit(Long habitId);

}
