package com.training.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long profileId;
	
	private String name;
	private long mobileNo;
	private char gender;
	private float percentage;
	private double fee;
	private boolean isMember;
	private LocalDate dob;
	private LocalDateTime joinedAt;
	
	@ManyToOne
    @JoinColumn(name = "dept_id") // FK
    private Department dept;

    @PrePersist
    public void onCreate() {
        this.joinedAt = LocalDateTime.now();
    }
	
	public Student() {
	}

	public Student( String name, long mobileNo, char gender, float percentage,
			double fee, boolean isMember, LocalDate dob) {
		super();
		this.name = name;
		this.mobileNo = mobileNo;
		this.gender = gender;
		this.percentage = percentage;
		this.fee = fee;
		this.isMember = isMember;
		this.dob = dob;
	}

	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public long getProfileId() {
		return profileId;
	}

	public void setProfileId(long profileId) {
		this.profileId = profileId;
	}

	public void setMember(boolean isMember) {
		this.isMember = isMember;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public float getPercentage() {
		return percentage;
	}

	public void setPercentage(float percentage) {
		this.percentage = percentage;
	}

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}

	public boolean getIsMember() {
		return isMember;
	}

	public void setIsMember(boolean isMember) {
		this.isMember = isMember;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public LocalDateTime getJoinedAt() {
		return joinedAt;
	}

	public void setJoinedAt(LocalDateTime joinedAt) {
		this.joinedAt = joinedAt;
	}
	

	public Department getDept() {
		return dept;
	}

	public void setDept(Department dept) {
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Student [profileId=" + profileId + ", name=" + name + ", mobileNo=" + mobileNo + ", gender=" + gender
				+ ", percentage=" + percentage + ", fee=" + fee + ", isMember=" + isMember + ", dob=" + dob
				+ ", joinedAt=" + joinedAt + "]";
	}

	
}