package com.ibm.hibernate_simple_crud_operation.controller;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;
import com.ibm.hibernate_simple_crud_operation.entity.Student;

public class GetStudentByIdController {

	public static void main(String[] args) {
		Student student=new StudentDao().getStudentByIdDao(52352);
		
		if(student!=null) {
			System.out.println(student);
		}else {
			System.out.println("given id is not found");
		}
	}

}
