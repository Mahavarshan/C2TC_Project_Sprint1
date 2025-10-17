package com.tnsif.sprint1.service;
import java.util.*;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.sprint1.entity.Drive;
import com.tnsif.sprint1.repository.DriveRepo;
@Service
public class DriveService {

	@Autowired
	private DriveRepo driveRepo;
	
	
	public void addDrive(Drive drive)//create
	{
		driveRepo.save(drive);
	}
	
	
	public void deleteDrive(int id)//delete
	{
		driveRepo.deleteById(id);
	}
	
	
	public void updateDrive(int id, Drive updatedDrive )//update
	{
		Drive drive = driveRepo.findById(id).orElseThrow(() -> new RuntimeException("Drive not found with id: " + id));

        drive.setCompany(updatedDrive.getCompany());
        drive.setRole(updatedDrive.getRole());
        drive.setCtc(updatedDrive.getCtc());
        drive.setRequiredCgpa(updatedDrive.getRequiredCgpa());

        driveRepo.save(drive);
	}
	
	
	public List<Drive> readAll()	//read
	{
		return driveRepo.findAll();
	}
	
	
	public void deleteAll() //delete all
	{
		driveRepo.deleteAll();
	}
	
}
