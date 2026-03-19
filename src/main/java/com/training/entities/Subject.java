package com.training.entities;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @ElementCollection
    private List<String> topics; // ❗ array not recommended

    private double duration;
    private double price;

   @ManyToMany(mappedBy = "subjects")
    private Set<Course> courses=new HashSet<Course>();

    public Subject() {}

	public Subject(String name, List<String> topics, double duration, double price) {
		super();
		this.name = name;
		this.topics = topics;
		this.duration = duration;
		this.price = price;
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

	public List<String> getTopics() {
		return topics;
	}

	public void setTopics(List<String> topics) {
		this.topics = topics;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		this.duration = duration;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	public Set<Course> getCourse() {
		return courses;
	}

	public void setCourse(Set<Course> courses) {
//		courses.forEach(c->c.addSubject(this));
		this.courses = courses;
	}

	@Override
	public String toString() {
		return "Subject [id=" + id + ", name=" + name + ", topics=" + topics + ", duration=" + duration
				+ ", price=" + price + "]";
	}
}
