package com.nit.StudentManagementSystemApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.StudentManagementSystemApp.entity.Student;
@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {
	
	

}
