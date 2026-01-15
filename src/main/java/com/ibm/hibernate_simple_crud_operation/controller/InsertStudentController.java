package com.ibm.hibernate_simple_crud_operation.controller;

import java.time.LocalDate;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;
import com.ibm.hibernate_simple_crud_operation.entity.Student;

public class InsertStudentController {

	public static void main(String[] args) {
		
		Student student = new Student();
		
		student.setId(65564);
		student.setName("Honey");
		student.setEmail("hn@gmail.com");
		student.setPhone(764364251);
		student.setPassword("ho@123");
		student.setDob(LocalDate.parse("1999-09-12"));
		
		new StudentDao().saveStudentDao(student);
	}
}
