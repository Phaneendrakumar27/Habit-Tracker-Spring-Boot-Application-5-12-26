package com.project.habittracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.habittracker.model.HabitTracker;
import com.project.habittracker.repo.HabitTrackerRepo;

//Implementing business logics
@Service
public class HabitTrackerServiceImpl implements HabitTrackerService{
	
	@Autowired
	HabitTrackerRepo habitTrackerRepo;

	@Override
	public HabitTracker createHabit(HabitTracker habitTracker) {
		return habitTrackerRepo.save(habitTracker);//Insertion
	}

	@Override
	public List<HabitTracker> getAllHabits() {
		return habitTrackerRepo.findAll();//Reading all the rows
	}

	@Override
	public HabitTracker getHabit(Long habitId) {
		return habitTrackerRepo.findById(habitId).get();//Read the habit based on ID
	}

	@Override
	public List<HabitTracker> getHabit(String category) {
		return habitTrackerRepo.findByCategory(category);
	}

	@Override
	public HabitTracker updateHabit(HabitTracker habitTracker, Long habitId) {
		HabitTracker dbHabitTracker = getHabit(habitId);
		dbHabitTracker.setHabitName(habitTracker.getHabitName());
		dbHabitTracker.setCategory(habitTracker.getCategory());
		dbHabitTracker.setDescription(habitTracker.getDescription());
		dbHabitTracker.setFrequency(habitTracker.getFrequency());
		dbHabitTracker.setStartDate(habitTracker.getStartDate());
		dbHabitTracker.setCreatedAt(habitTracker.getCreatedAt());
		dbHabitTracker.setTargetCount(habitTracker.getTargetCount());
		dbHabitTracker.setStatus(habitTracker.getStatus());
		return habitTrackerRepo.save(dbHabitTracker);
	}

	@Override
	public void deleteHabit(Long habitId) {
		habitTrackerRepo.deleteById(habitId);
	}

}
