package com.training.dao;

import java.util.List;

import com.training.entities.Student;

public interface StudentDao {
	int addStudent(Student student);
	boolean editStudent(int id, Student student);
	boolean deleteStudentById(int id);
	Student getStudentByEmail(String email);
	List<Student> getAllStudents();
	 

}
