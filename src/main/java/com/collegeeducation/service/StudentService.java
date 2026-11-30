package com.collegeeducation.service;

import java.util.List;

import com.collegeeducation.dto.SingleStudentDto;
import com.collegeeducation.dto.StudentDto;
import com.collegeeducation.dto.StudentLeaveDto;

public interface StudentService {

	SingleStudentDto getStudentById(Long studentId);

	StudentLeaveDto applyLeave(StudentLeaveDto studentLeaveDto);

	List<StudentLeaveDto> getAllAppliedLeavesByStudentId(Long userId);

	StudentDto updateStudent(Long studentId, StudentDto studentDto);
	

}
