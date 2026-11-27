package com.example.Course.Registration.System.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Course.Registration.System.Model.Course;
import com.example.Course.Registration.System.Model.CourseRegistry;
import com.example.Course.Registration.System.Repository.CourseRegistryRepo;
import com.example.Course.Registration.System.Repository.CourseRepositor;

@Service
public class CourseService{

	     @Autowired
	    CourseRepositor repositor;
	    
	    @Autowired
	    CourseRegistryRepo courseRegistryRepo; 
	      
	
	public List<Course> availableCourse(){
		
		return repositor.findAll();
	}

	public List<CourseRegistry> enrolledStudent(){
		
		return courseRegistryRepo.findAll();
	}

	public void enrollCourse(String name, String email, String courseName){
		 
		    CourseRegistry courseRegistry=new CourseRegistry(name,email,courseName);
		    
		     courseRegistryRepo.save(courseRegistry);
	}

	   
}
