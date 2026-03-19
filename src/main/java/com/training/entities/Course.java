package com.training.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private double fee;
    private double duration;
    private String affilatedBy;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "student_course",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "subject_id")
        )
    private Set<Subject> subjects = new HashSet<>();

    // helper method (VERY IMPORTANT)
    public void addSubject(Subject subject) {
        subjects.add(subject);
        subject.getCourse().add(this);
    }

    public void removeSubject(Subject subject) {
        subjects.remove(subject);
        subject.getCourse().remove(this);
    }
	public Course(String name, double fee, double duration, String affilatedBy) {
		super();
		this.name = name;
		this.fee = fee;
		this.duration = duration;
		this.affilatedBy = affilatedBy;
	}

	public Course() {
		super();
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

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		this.duration = duration;
	}

	public String getAffilatedBy() {
		return affilatedBy;
	}

	public void setAffilatedBy(String affilatedBy) {
		this.affilatedBy = affilatedBy;
	}

	public Set<Subject> getSubjects() {
		return subjects;
	}

	public void setSubjects(Set<Subject> subjects) {
		subjects.forEach((s)->s.getCourse().add(this));
		this.subjects = subjects;
	}

	@Override
	public String toString() {
		return "Course [id=" + id + ", name=" + name + ", fee=" + fee + ", duration=" + duration + ", affilatedBy="
				+ affilatedBy + "]";
	}
	
}
