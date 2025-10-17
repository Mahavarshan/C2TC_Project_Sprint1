package com.tnsif.sprint1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.sprint1.entity.College;
import com.tnsif.sprint1.repository.CollegeRepo;

@Service
public class CollegeService {

	private CollegeRepo collegeRepo;
 
	@Autowired
	public CollegeService(CollegeRepo collegeRepo) {
		this.collegeRepo = collegeRepo;
	}
	
	public CollegeService() {}
 
	//saving the college info
	public  void addCollegeInfo(College college) {
		collegeRepo.save(college);
	}
	
	//changing the placement officer
	public void changePlacementOfficer(int id, String newOfficer)
	{
		College college = collegeRepo.findById(id).orElseThrow(() -> new RuntimeException("College not found with id: " + id));
		college.setPlacementOfficer(newOfficer);
		collegeRepo.save(college);
	}
	
	//changing the number of years
	public void changeYears(int id, int year)
	{
		College college = collegeRepo.findById(id).orElseThrow(() -> new RuntimeException("College not found with id: " + id));
		college.setYears(year);
		collegeRepo.save(college);
	}

	public List<College> readAllCollegeData() {
		// TODO Auto-generated method stub
		return collegeRepo.findAll();
	}

	public void deleteCollegeById(int id) {
		// TODO Auto-generated method stub
		collegeRepo.deleteById(id);
	}
	
	
	
}
