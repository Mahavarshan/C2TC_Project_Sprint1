package com.tnsif.sprint1.controller;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tnsif.sprint1.entity.College;
import com.tnsif.sprint1.entity.Drive;
import com.tnsif.sprint1.entity.Student;
import com.tnsif.sprint1.entity.WeeklyTraining;
import com.tnsif.sprint1.service.CollegeService;
import com.tnsif.sprint1.service.DriveService;
import com.tnsif.sprint1.service.StudentService;
import com.tnsif.sprint1.service.TrainingService;

@RestController
public class CollegeController {

	private CollegeService collegeService;
	private DriveService driveService;
	private StudentService studentService;
	private TrainingService trainingService;
	
	@Autowired
	public CollegeController(CollegeService collegeService, DriveService driveService ,StudentService studentService, TrainingService trainingService)
	{
		this.collegeService=collegeService;
		this.driveService=driveService;
		this.studentService=studentService;
		this.trainingService=trainingService;
	}
	
	
	//---------------------------------------------------------Drive------------------------------------------
	
	@PostMapping("/api/drive")
	public String addDrive(@RequestBody Drive drive)
	{
		driveService.addDrive(drive);
		return "Drive Scheduled Successfully";
	}
	
	@PutMapping("/api/drive/{driveid}")
	public String updateDrive(@PathVariable ("driveid") int id, @RequestBody Drive drive)
	{
		driveService.updateDrive(id, drive);
		return "Drive Updated Successfully";
	}
	
	@DeleteMapping("/api/drive/{driveid}")
	public String deleteDrive(@PathVariable ("driveid") int id)
	{
		driveService.deleteDrive(id);
		return "Drive Deleted Successfully";
	}
	
	@GetMapping("/api/drive")
	public List<Drive> readAll()
	{
		return driveService.readAll();
	}
	
	@DeleteMapping("/api/drive/deleteAll")
	public String deleteAll()
	{
		driveService.deleteAll();
		return "All the records are deleted";
	}
	
	
	
	//-----------------------------------------------College--------------------------------------------
	
	
	@PostMapping("/api/college")
	public String addCollegeInfo(@RequestBody College college)
	{
		collegeService.addCollegeInfo(college);
		return "College Information saved Successfully";
	}
	
	@PutMapping("/api/college/{id}/changePlacementOfficer")
	public String changePlacementOfficer(@PathVariable int id, @RequestParam String officer)
	{
		collegeService.changePlacementOfficer( id, officer);
		return "Placement officer updated.";
	}
	
	@PutMapping("/api/college/{id}/changeYears")
	public String changeYears(@PathVariable int id, @RequestParam int yrs)
	{
		collegeService.changeYears(id, yrs);
		return "years updated.";
	}
	
	@GetMapping("/api/college")
	public List<College> readAllCollegeData()
	{
		return collegeService. readAllCollegeData();
	}
	
	@DeleteMapping("/api/college/{id}")
	public String deleteCollege(@PathVariable int id)
	{
		collegeService.deleteCollegeById(id);
		return "College deleted Successfully";
	}
	
	//-----------------------------------------training-----------------------------------------------------------------
	
	@PostMapping("/api/training")
	public String addTraining(@RequestBody WeeklyTraining training)
	{
		trainingService.addTraining(training);
		return "Training Scheduled Successfully";
	}
	
	@PutMapping("/api/training/{day}")
	public String updateTraining(@PathVariable String day, @RequestBody WeeklyTraining training)
	{
		trainingService.updateTraining(day, training);
		return "training Updated Successfully";
	}
	
	@DeleteMapping("/api/training/{day}")
	public String deleteTaining(@PathVariable String day)
	{
		trainingService.deleteTraining(day);
		return "Training Deleted Successfully";
	}
	
	@GetMapping("/api/training")
	public List<WeeklyTraining> getAllTraining()
	{
		return trainingService.getAllTraining();
	}
	
	@DeleteMapping("/api/training/deleteAll")
	public String deleteAllTraining()
	{
		trainingService.deleteAllTraining();
		return "All the trainings are cancelled";
	}
	
	//------------------------------------------------student----------------------------------------------------
	
	@PostMapping("/api/student")
    public String addStudent(@RequestBody Student student) {
        studentService.addStudent(student);
        return "Student record created successfully";
    }

    @PutMapping("api/student/{stuid}")
    public String updateStudent(@PathVariable("stuid") Integer id, @RequestBody Student student) {
        studentService.updateStudent(id, student);
        return "Student record updated successfully";
    }

   
    @DeleteMapping("api/student/{stuid}")
    public String deleteStudent(@PathVariable("stuid") Integer id) {
        studentService.deleteStudent(id);
        return "Student record deleted successfully";
    }

    
    @GetMapping("api/student")
    public List<Student> readAllStudent() {
        return studentService.readAllStudent();
    }

    
    @DeleteMapping("api/student/deleteAll")
    public String deleteAllStudent() {
        studentService.deleteAllStudent();
        return "All student records have been deleted";
    }
	
}
