package com.student.controller;

import com.student.model.Student;
import com.student.service.StudentService;
import com.student.service.StudentServiceImpl;

public class StudentController {
	private StudentService service = new StudentServiceImpl();

	public void getAll() {
		// TODO Auto-generated method stub
		service.getAll();
		
	}

	public void save(Student student) {
		
		service.save(student);
	}

}
