package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.config.Config;
import com.dao.StudentADAO;
import com.entity.Students;

public class Application {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(Config.class);
		
		StudentADAO studentADAO = context.getBean(StudentADAO.class,"studentADAO");
//		update(studentADAO);
//		delete(studentADAO);
		Students st=new Students("Davali",60);
		studentADAO.saveStudent(st);
		
	
	}

	private static void delete(StudentADAO studentADAO) {
		Students st=new Students(1,"",0);
		studentADAO.deleteStudent(st);
	}

	private static void update(StudentADAO studentADAO) {
		Students stu = studentADAO.getStudent(1);
		stu.setMarks(50);
		studentADAO.updateStudent(stu);
	}

	private static void get(StudentADAO studentADAO) {
		Students student = studentADAO.getStudent(1);
		System.out.println(student);
	}

	private static void save(StudentADAO studentADAO) {
		Students st=new Students("Fayaz",40);
		studentADAO.saveStudent(st);
	}
}
