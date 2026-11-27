package com.example.Course.Registration.System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Course.Registration.System.Model.Course;

@Repository
public interface CourseRepositor extends JpaRepository<Course,String>{

	     
}
