package com.example.Course.Registration.System.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Course.Registration.System.Model.Course;
import com.example.Course.Registration.System.Model.CourseRegistry;
import com.example.Course.Registration.System.Service.CourseService;

import java.util.*;

@RestController
@CrossOrigin(origins ="http://localhost:5500")
public class CourseController{

	     @Autowired
	     CourseService service;
	
	    @GetMapping("/courses")
	    public List<Course> availableCourses(){
	    	
	    	     return service.availableCourse();
	    }
	    
	    @GetMapping("/courses/enrolled")
	    public List<CourseRegistry> enrolledStudent(){
	    	
	    	       return service.enrolledStudent();
	    }
	    
	    @PostMapping("/courses/register")
	    public String enrollCourse(@RequestParam("name") String name,@RequestParam("email") String email,@RequestParam("courseName")String courseName){
	    	
	    	        service.enrollCourse(name,email,courseName);
	    	    
	    	    return "Congratulations "+name+"  Enrollment Successfull for "+courseName; 
	   }
 }
