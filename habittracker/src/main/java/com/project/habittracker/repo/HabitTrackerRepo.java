package com.project.habittracker.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.habittracker.model.HabitTracker;

public interface HabitTrackerRepo extends JpaRepository<HabitTracker, Long>{

	public abstract List<HabitTracker> findByCategory(String category);

}
