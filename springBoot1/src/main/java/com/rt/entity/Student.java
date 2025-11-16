package com.rt.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.Email;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;

//@Table(name="studentData")
@Entity
public class Student {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Positive(message = "Enter positive number")
	private long roll_no;
	@Size(min = 2,max = 24,message = "Minimun 2 letters and maximum 24")
	private String name;
	
	@Pattern(regexp ="^(?=.*\\d{6})(?!.*\\d{6}$).*",
			message = "Address must require 6-digit PIN code")
	private String address;
	private String course;
	
	@Pattern(regexp = "^\\d{12}$", message = "Aadhaar must be 12 digits")
	private String aadhar;
	
	@Past(message = "Enter Past Date Of Birth")
	private Date dob;
	
	@Email(message = "Invalid Email..!")
	private String email;
	
	
	public Student() {}
	
	public Student(long roll_no, String name, String address, String course,String aadhar,Date dob,String email) {
		super();
		this.roll_no = roll_no;
		this.name = name;
		this.address = address;
		this.course = course;
		this.aadhar = aadhar;
		this.dob=dob;
		this.email=email;
	}
	
	public long getRoll_no() {
		return roll_no;
	}
	
	public void setRoll_no(long roll_no) {
		this.roll_no = roll_no;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getAddress() {
		return address;
	}
	
	public void setAddress(String address) {
		this.address = address;
	}
	
	public String getCourse() {
		return course;
	}
	
	public void setCourse(String course) {
		this.course = course;
	}

	public String getAadhar() {
		return aadhar;
	}

	public void setAadhar(String aadhar) {
		this.aadhar = aadhar;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
}
