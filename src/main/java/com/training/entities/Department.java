package com.training.entities;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "departments")
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String name;
	private String departmentHead;
	
	@OneToMany(mappedBy = "dept", fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
	private Set<Student> students;

	public Department() {
		super();
	}

	public Department(String name, String departmentHead) {
		super();
		this.name = name;
		this.departmentHead = departmentHead;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartmentHead() {
		return departmentHead;
	}

	public void setDepartmentHead(String departmentHead) {
		this.departmentHead = departmentHead;
	}

	public Set<Student> getStudents() {
		return students;
	}

	public void setStudents(Set<Student> students) {
		students.forEach((s)->s.setDept(this));
		this.students = students;
		
	}

	   // helper methods (VERY IMPORTANT)
    public void addStudent(Student student) {
        students.add(student);
        student.setDept(this);
    }

    public void removeStudent(Student student) {
        students.remove(student);
        student.setDept(null);
    }
	
	@Override
	public String toString() {
		return "Department [id=" + id + ", name=" + name + ", departmentHead=" + departmentHead + "]";
	}
		
}
