package com.collegeeducation.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.collegeeducation.dto.StudentDto;
import com.collegeeducation.enums.UserRole;

@Entity
@Table(name="users")
public class User {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	private String name;
	private String email;
	private String password;
	private String fatherName;
	private String montherName;
	private Date dob;
	private String address;
	private String StudentClass;
	private String gender;
	private String logoutMsg;
	
	public String getLogoutMsg() {
		return logoutMsg;
	}
	public void setLogoutMsg(String logoutMsg) {
		this.logoutMsg = logoutMsg;
	}
	private UserRole role;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public UserRole getRole() {
		return role;
	}
	public void setRole(UserRole role) {
		this.role = role;
	}
	public String getFatherName() {
		return fatherName;
	}
	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}
	public String getMontherName() {
		return montherName;
	}
	public void setMontherName(String montherName) {
		this.montherName = montherName;
	}
	
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getStudentClass() {
		return StudentClass;
	}
	public void setStudentClass(String studentClass) {
		StudentClass = studentClass;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public StudentDto getStudentDto() {
		StudentDto studentDto=new StudentDto();
		studentDto.setId(id);
		studentDto.setEmail(email);
		studentDto.setAddress(address);
		studentDto.setDob(dob);
		studentDto.setStudentClass(StudentClass);
		studentDto.setFatherName(fatherName);
		studentDto.setMotherName(montherName);
		studentDto.setGender(gender);
		studentDto.setPassword(password);
		return studentDto;
		
	}
	

}
