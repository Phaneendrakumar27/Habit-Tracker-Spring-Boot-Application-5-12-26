package com.project.habittracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.habittracker.model.HabitTracker;
import com.project.habittracker.service.HabitTrackerService;

//Creating mapping
//http://localhost:1110/habit/getHabits
@RestController
@RequestMapping("/habit")
public class HabitController {
	
	@Autowired
	HabitTrackerService habitTrackerService;
	
	@PutMapping("/update/{habitId}")
	HabitTracker updateHabit(@PathVariable Long habitId,@RequestBody HabitTracker habitTracker){
		return habitTrackerService.updateHabit(habitTracker,habitId);
	}
	
	@DeleteMapping("/del/{habitId}")
	String deleteHabit(@PathVariable Long habitId) {
		habitTrackerService.deleteHabit(habitId);
		return "Habit with ID " + habitId + "Deleted Successfully";
	}
	
	@GetMapping("/getHabit/cat/{category}")
	List<HabitTracker> getHabit(@PathVariable String category) {
		return habitTrackerService.getHabit(category);
	}
	
	@GetMapping("/getHabit/{habitId}")
	HabitTracker getHabit(@PathVariable Long habitId) {
		return habitTrackerService.getHabit(habitId);
	}
	
	@GetMapping("/getHabits")
	List<HabitTracker>getAllHabits(){
		return habitTrackerService.getAllHabits();
	}
	
	@GetMapping("/hello")
	String hello123() {
		return "Spring is more simple";
	}
    @PostMapping("/create")
	public HabitTracker createHabit(@RequestBody HabitTracker habitTracker) {
    	System.out.println(habitTracker);
		return habitTrackerService.createHabit(habitTracker);
	}

}
