package com.tnsif.sprint1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.sprint1.entity.WeeklyTraining;
import com.tnsif.sprint1.repository.TrainingRepo;

@Service
public class TrainingService {

	TrainingRepo trainingRepo;
	public TrainingService() {}
	
	@Autowired
	public TrainingService( TrainingRepo trainingRepo)
	{
		this.trainingRepo=trainingRepo;
	}
	

	public void addTraining(WeeklyTraining training) 
	{
		trainingRepo.save(training);
	}

	public void  updateTraining(String day, WeeklyTraining newTraining) {
		// TODO Auto-generated method stub
		 WeeklyTraining training = trainingRepo.findById(day).orElseThrow(() -> new RuntimeException("No training Schedule found"));
		 training.setDurationInHours(newTraining.getDurationInHours());
		 training.setNoOfStudent(newTraining.getNoOfStudent());
		 training.setSessionType(newTraining.getSessionType());
		 training.setTrainerName(newTraining.getTrainerName());
		 training.setCompanySpecificTraining(newTraining.getCompanySpecificTraining());
		 
		 trainingRepo.save(training);
	}

	public  void deleteTraining(String day) {
		// TODO Auto-generated method stub
		trainingRepo.deleteById(day);
	}

	public List<WeeklyTraining> getAllTraining() {
		// TODO Auto-generated method stub
		return trainingRepo.findAll();
	}

	public void deleteAllTraining() {
		// TODO Auto-generated method stub
		trainingRepo.deleteAll();
		
	}
	
}
