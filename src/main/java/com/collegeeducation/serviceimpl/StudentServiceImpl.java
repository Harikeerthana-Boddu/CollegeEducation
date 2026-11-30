
package com.collegeeducation.serviceimpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.collegeeducation.dto.SingleStudentDto;
import com.collegeeducation.dto.StudentDto;
import com.collegeeducation.dto.StudentLeaveDto;
import com.collegeeducation.entity.StudentLeave;
import com.collegeeducation.entity.User;
import com.collegeeducation.enums.StudentLeaveStatus;
import com.collegeeducation.repository.StudentLeaveRepository;
import com.collegeeducation.repository.UserRepository;
import com.collegeeducation.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class StudentServiceImpl implements StudentService {
private final UserRepository userRepository;

private final StudentLeaveRepository studentLeaveRepository;

@Override
public SingleStudentDto getStudentById(Long studentId) {
	Optional<User> optionalUser=userRepository.findById(studentId);
	
	SingleStudentDto singleStudentDto=new SingleStudentDto();
	optionalUser.ifPresent(User->singleStudentDto.setStudentDto(User.getStudentDto()));
	return singleStudentDto;


}

@Override
public StudentLeaveDto applyLeave(StudentLeaveDto studentLeaveDto) {
	// TODO Auto-generated method stub
	Optional<User> optionalUser=userRepository.findById(studentLeaveDto.getUserId());
	if(optionalUser.isPresent())
	{
    StudentLeave studentLeave=new  StudentLeave();
    studentLeave.setSubject(studentLeaveDto.getSubject());
    studentLeave.setBody(studentLeaveDto.getBody());
    studentLeave.setDate(studentLeaveDto.getDate());
    studentLeave.setStudentLeaveStatus(StudentLeaveStatus.Pending);
    studentLeave.setUser(optionalUser.get());
    StudentLeave submittedStudentLeave=studentLeaveRepository.save(studentLeave);
    StudentLeaveDto studentLeaveDto1=new StudentLeaveDto();
    studentLeaveDto1.setId(submittedStudentLeave.getId());
    return studentLeaveDto1;
    
    
    
	}
	
	return null;
}

@Override
public List<StudentLeaveDto> getAllAppliedLeavesByStudentId(Long studentId) {
	return studentLeaveRepository.findAllByUserId(studentId).stream().map(StudentLeave::getStudentLeaveDto).collect(Collectors.toList());
}

@Override
public StudentDto updateStudent(Long studentId, StudentDto studentDto) {
	Optional<User> optionalUser=userRepository.findById(studentId);
	if(optionalUser.isPresent())
	{
		User user=optionalUser.get();
		user.setName(studentDto.getName());
		user.setEmail(studentDto.getEmail());
		user.setGender(studentDto.getGender());
		user.setAddress(studentDto.getAddress());
		user.setDob(studentDto.getDob());
		user.setFatherName(studentDto.getFatherName());
		user.setMontherName(studentDto.getMotherName());
		user.setStudentClass(studentDto.getStudentClass());
		User updatedStudent=userRepository.save(user);
		StudentDto updatedStudentDto=new StudentDto();
		updatedStudentDto.setId(updatedStudent.getId());
		return updatedStudentDto;
	}
	return null;
}
}
