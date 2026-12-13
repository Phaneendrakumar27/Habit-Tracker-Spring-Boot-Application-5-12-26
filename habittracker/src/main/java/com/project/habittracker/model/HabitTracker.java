package com.project.habittracker.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="habittracker")
@Data
@Getter
@Setter
public class HabitTracker {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long habitId;
	String habitName;
	String description;
	String category;
	String frequency;
	LocalDate startDate;
	Integer targetCount;
	Integer completedCount;
	String status;
	LocalDateTime createdAt;
	

}
