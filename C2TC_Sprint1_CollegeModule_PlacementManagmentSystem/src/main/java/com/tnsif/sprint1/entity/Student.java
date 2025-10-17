package com.tnsif.sprint1.entity;

import com.tnsif.sprint1.repository.StudentRepo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
public class Student {
  @Id
  private Integer stuId;
  private String name;
  private String email;
  private String Department;
  private float cgpa;
  private boolean placed;
  private int currentArrears;
  private int historyofArrears;
  
  public Student()
  {
	  
  }
  
  
  public Student(Integer stuId, String name, String email, String department, float cgpa, boolean placed,
		int currentArrears, int historyofArrears) {
	super();
	this.stuId = stuId;
	this.name = name;
	this.email = email;
	Department = department;
	this.cgpa = cgpa;
	this.placed = placed;
	this.currentArrears = currentArrears;
	this.historyofArrears = historyofArrears;
}


  public Integer getStuId() {
	return stuId;
  }
  public void setStuId(Integer stuId) {
	this.stuId = stuId;
  }
  public String getName() {
	return name;
  }
  public void setName(String name) {
	this.name = name;
  }
  public String getEmail() {
	return email;
  }
  public void setEmail(String email) {
	this.email = email;
  }
  public String getDepartment() {
	return Department;
  }
  public void setDepartment(String department) {
	Department = department;
  }
  public float getCgpa() {
	return cgpa;
  }
  public void setCgpa(float cgpa) {
	this.cgpa = cgpa;
  }
  public boolean isPlaced() {
	return placed;
  }
  public void setPlaced(boolean placed) {
	this.placed = placed;
  }
  public int getCurrentArrears() {
	return currentArrears;
  }
  public void setCurrentArrears(int currentArrears) {
	this.currentArrears = currentArrears;
  }
  public int getHistoryofArrears() {
	return historyofArrears;
  }
  public void setHistoryofArrears(int historyofArrears) {
	this.historyofArrears = historyofArrears;
  }
  
  
  
}
