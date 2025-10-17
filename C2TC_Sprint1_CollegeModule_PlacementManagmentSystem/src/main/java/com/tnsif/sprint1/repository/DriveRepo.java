package com.tnsif.sprint1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tnsif.sprint1.entity.Drive;
@Repository

public interface DriveRepo extends JpaRepository<Drive,Integer>{

}
