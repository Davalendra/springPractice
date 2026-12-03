package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.entity.Students;

import jakarta.persistence.Entity;
import jakarta.transaction.Transactional;
@Transactional
@Component//for bean creation
public class StudentADAO {
	@Autowired
	SessionFactory sf;
	
	private Session getSession()
	{
		Session currentSession = sf.getCurrentSession();
		return currentSession;
	}
	public void saveStudent(Students stu)
	{
		Session session = getSession();
		session.persist(stu);
	}
	public Students getStudent(int id)
	{
		Session session = getSession();
		
		Students students = session.find(Students.class, id);
		return students;
	}
	public void updateStudent(Students stu)
	{
		Session session = getSession();
		session.merge(stu);
		System.out.println("Update data");
	}
	
	public void deleteStudent(Students st)
	{
		Session session=getSession();
		session.remove(st);
		System.out.println("deleted ...");
	}
}
