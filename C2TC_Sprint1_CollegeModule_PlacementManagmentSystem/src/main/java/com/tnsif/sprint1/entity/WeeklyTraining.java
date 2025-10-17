package com.tnsif.sprint1.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class WeeklyTraining {

	@Id
	private String day;
	private String TrainerName;
	private String SessionType;
	private int durationInHours;
	private String companySpecificTraining;
	private int noOfStudent;
	
	public WeeklyTraining() {}
	
	
	public WeeklyTraining(String day, String trainerName, String sessionType, int durationInHours,
			String companySpecificTraining, int noOfStudent) {
		super();
		this.day = day;
		TrainerName = trainerName;
		SessionType = sessionType;
		this.durationInHours = durationInHours;
		this.companySpecificTraining = companySpecificTraining;
		this.noOfStudent = noOfStudent;
	}


	public String getDay() {
		return day;
	}
	public void setDay(String day) {
		this.day = day;
	}
	public String getTrainerName() {
		return TrainerName;
	}
	public void setTrainerName(String trainerName) {
		TrainerName = trainerName;
	}
	public String getSessionType() {
		return SessionType;
	}
	public void setSessionType(String sessionType) {
		SessionType = sessionType;
	}
	public int getDurationInHours() {
		return durationInHours;
	}
	public void setDurationInHours(int durationInHours) {
		this.durationInHours = durationInHours;
	}
	public String getCompanySpecificTraining() {
		return companySpecificTraining;
	}
	public void setCompanySpecificTraining(String vompanySpecificTraining) {
		this.companySpecificTraining = vompanySpecificTraining;
	}
	public int getNoOfStudent() {
		return noOfStudent;
	}
	public void setNoOfStudent(int noOfStudent) {
		this.noOfStudent = noOfStudent;
	}
	
	
	
}
