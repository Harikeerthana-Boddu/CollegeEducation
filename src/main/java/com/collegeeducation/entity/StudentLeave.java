package com.collegeeducation.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.collegeeducation.dto.StudentLeaveDto;
import com.collegeeducation.enums.StudentLeaveStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Entity
@Data

public class StudentLeave {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String subject;
private String body;
private Date date;
private StudentLeaveStatus studentLeaveStatus;
@ManyToOne(fetch=FetchType.LAZY, optional=false)
@JoinColumn(name="user_id", nullable=false)
@JsonIgnore
@OnDelete(action=OnDeleteAction.CASCADE)
private User user;
public StudentLeaveDto getStudentLeaveDto() {
	StudentLeaveDto studentLeaveDto=new StudentLeaveDto();
	studentLeaveDto.setId(id);
	studentLeaveDto.setBody(body);
	studentLeaveDto.setDate(date);
	studentLeaveDto.setSubject(subject);
	studentLeaveDto.setStudentLeaveStatus(studentLeaveStatus);
	studentLeaveDto.setUserId(user.getId());
	
	return studentLeaveDto;
	
}

}
