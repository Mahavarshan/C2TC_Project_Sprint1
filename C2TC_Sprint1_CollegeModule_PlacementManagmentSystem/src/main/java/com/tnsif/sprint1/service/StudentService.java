package com.tnsif.sprint1.service;
import java .util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.sprint1.entity.Student;
import com.tnsif.sprint1.repository.StudentRepo;
@Service
public class StudentService {

	@Autowired
    private StudentRepo studentRepo;
	
    public void addStudent(Student student)
    {
        studentRepo.save(student);
    }

    public List<Student> readAllStudent() 
    {
        return studentRepo.findAll();
    }

    public void updateStudent(Integer id, Student studentDetails) 
    {
       
        Optional<Student> optionalStudent = studentRepo.findById(id);

        if (optionalStudent.isPresent()) {
            Student existingStudent = optionalStudent.get();
            existingStudent.setName(studentDetails.getName());
            existingStudent.setEmail(studentDetails.getEmail());
            existingStudent.setDepartment(studentDetails.getDepartment());
            existingStudent.setCgpa(studentDetails.getCgpa());
            existingStudent.setPlaced(studentDetails.isPlaced());
            existingStudent.setCurrentArrears(studentDetails.getCurrentArrears());
            existingStudent.setHistoryofArrears(studentDetails.getHistoryofArrears());
            
            // Save the updated student record back to the database
            studentRepo.save(existingStudent);
        }
        else 
        {
            throw new RuntimeException("Student not found with id: " + id);
        }
    }

   
    public void deleteStudent(Integer id) {
        studentRepo.deleteById(id);
    }

    
    public void deleteAllStudent() {
        studentRepo.deleteAll();
    }
}
