package com.collegeeducation.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.collegeeducation.dto.TeacherDto;

import lombok.Data;

@Entity
@Data
@Table(name="teachers")
public class Teacher {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String gender;
	private String department;
	private String qualification;
	private Date dob;
	private String address;
	public TeacherDto getTeacherDto()
	{
		TeacherDto teacherDto=new TeacherDto();
		teacherDto.setId(id);
		teacherDto.setName(name);
		teacherDto.setGender(gender);
		teacherDto.setDob(dob);
		teacherDto.setAddress(address);
		teacherDto.setDepartment(department);
		teacherDto.setQualification(qualification);
		return teacherDto;
		
	}
}
