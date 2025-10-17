package com.tnsif.sprint1.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class College {
	
	@Id
	private Integer collegeId;
	private String collegeName;
	private String officialEmail;
	private String placementOfficer;
	private boolean aggregated;
	private int years;
	public Integer getCollegeId() {
		return collegeId;
	}
	public void setCollegeId(Integer collegeId) {
		this.collegeId = collegeId;
	}
	public String getCollegeName() {
		return collegeName;
	}
	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}
	public String getOfficialEmail() {
		return officialEmail;
	}
	public void setOfficialEmail(String officialEmail) {
		this.officialEmail = officialEmail;
	}
	public String getPlacementOfficer() {
		return placementOfficer;
	}
	public void setPlacementOfficer(String placementOfficer) {
		this.placementOfficer = placementOfficer;
	}
	public boolean isAggregated() {
		return aggregated;
	}
	public void setAggregated(boolean aggregated) {
		this.aggregated = aggregated;
	}
	public int getYears() {
		return years;
	}
	public void setYears(int years) {
		this.years = years;
	}
	
	
}
