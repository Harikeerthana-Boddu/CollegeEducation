package com.collegeeducation.service;

import java.util.List;

import org.springframework.http.ResponseEntity.BodyBuilder;
import org.springframework.http.ResponseEntity.HeadersBuilder;

import com.collegeeducation.dto.FeeDto;
import com.collegeeducation.dto.SingleStudentDto;
import com.collegeeducation.dto.SingleTeacherDto;
import com.collegeeducation.dto.StudentDto;
import com.collegeeducation.dto.StudentLeaveDto;
import com.collegeeducation.dto.TeacherDto;

public interface AdminService {
	public void createAdminAccount();

	 StudentDto postStudent(StudentDto studentDto);
	 List<StudentDto> getAllStudents();
	 void deleteStudent(Long studentId);
	 SingleStudentDto getStudentById(Long studentId);
     StudentDto updateStudent(Long studentId, StudentDto studentDto);

	 FeeDto payFee(Long studentId, FeeDto feeDto);

	 List<StudentLeaveDto> getAllAppliedLeaves();

     StudentLeaveDto changeLeaveStatus(Long leaveId, String status);

	 TeacherDto postTeacher(TeacherDto teacherDto);

	 List<TeacherDto> getAlllTeachers();

	 void deleteTeacher(Long teacherId);

	 SingleTeacherDto getTeacherById(Long teacherId);

	 TeacherDto updateTeacher(Long teacherId, TeacherDto teacherDto);
}
