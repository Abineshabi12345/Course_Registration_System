package com.example.Course.Registration.System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Course.Registration.System.Model.CourseRegistry;

public interface CourseRegistryRepo extends JpaRepository<CourseRegistry,Integer>{

	  
}
