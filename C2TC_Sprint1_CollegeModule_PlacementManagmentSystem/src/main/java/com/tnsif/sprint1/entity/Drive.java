package com.tnsif.sprint1.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity

public class Drive {
 
	@Id
	private Integer driveid;
	private String company;
	private String role;
	private float ctc;
	private float requiredCgpa;
	private String location;
	public Drive() {}
	
	
	public Drive(Integer driveid, String company, String role, float ctc, float requiredCgpa, String location) {
		super();
		this.driveid = driveid;
		this.company = company;
		this.role = role;
		this.ctc = ctc;
		this.requiredCgpa = requiredCgpa;
		this.location = location;
	}


	public Integer getDriveid() {
		return driveid;
	}
	public void setDriveid(Integer driveid) {
		this.driveid = driveid;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public float getCtc() {
		return ctc;
	}
	public void setCtc(float ctc) {
		this.ctc = ctc;
	}
	public float getRequiredCgpa() {
		return requiredCgpa;
	}
	public void setRequiredCgpa(float requiredCgpa) {
		this.requiredCgpa = requiredCgpa;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	
	
}
