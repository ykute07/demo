package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.StudentService;

@RestController
public class StudentController {
	
private StudentService studentService;
	
@Autowired
	public void setStudentService(StudentService stusentService)
	{
		this.studentService = stusentService;
	}
	
	
}
