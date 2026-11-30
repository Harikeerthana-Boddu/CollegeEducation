package com.collegeeducation.serviceimpl;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.collegeeducation.dto.FeeDto;
import com.collegeeducation.dto.SingleStudentDto;
import com.collegeeducation.dto.SingleTeacherDto;
import com.collegeeducation.dto.StudentDto;
import com.collegeeducation.dto.StudentLeaveDto;
import com.collegeeducation.dto.TeacherDto;
import com.collegeeducation.entity.Fee;
import com.collegeeducation.entity.StudentLeave;
import com.collegeeducation.entity.Teacher;
import com.collegeeducation.entity.User;
import com.collegeeducation.enums.StudentLeaveStatus;
import com.collegeeducation.enums.UserRole;
import com.collegeeducation.repository.FeeRepository;
import com.collegeeducation.repository.StudentLeaveRepository;
import com.collegeeducation.repository.TeacherRepository;
import com.collegeeducation.repository.UserRepository;
import com.collegeeducation.service.AdminService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService{
	
	private final UserRepository userRepository;
	
	private final FeeRepository feeRepository;
	private final StudentLeaveRepository studentLeaveRepository;
	
	private final TeacherRepository teacherRepository;
	@PostConstruct
	public void createAdminAccount() {
		
		User admin=new User();
		admin.setEmail("admin@test.com");
		admin.setName("admin");
		admin.setPassword(new BCryptPasswordEncoder().encode("admin"));
		admin.setRole(UserRole.ADMIN);
		userRepository.save(admin); 
	}
	@Override
	public StudentDto postStudent(StudentDto studentDto) {
		Optional<User> optionalUser=userRepository.findFirstByEmail(studentDto.getEmail());
		if(optionalUser.isEmpty()) {
			User user=new User();
			BeanUtils.copyProperties(studentDto, user);
			user.setPassword(new BCryptPasswordEncoder().encode(studentDto.getPassword()));
			user.setRole(UserRole.STUDENT);
		User createdUser=userRepository.save(user);
		StudentDto createdStudentDto=new StudentDto();
		createdStudentDto.setId(createdUser.getId());
		createdStudentDto.setEmail(createdUser.getEmail());
		return studentDto;
		
	}
		return null;

}
	@Override
	public List<StudentDto> getAllStudents() {
		return userRepository.findAllByRole(UserRole.STUDENT).stream().map(User::getStudentDto).collect(Collectors.toList());
	}
	@Override
	public void deleteStudent(Long studentId) {
		userRepository.deleteById(studentId);
		
	}
	@Override
	public SingleStudentDto getStudentById(Long studentId) {
		Optional<User> optionalUser=userRepository.findById(studentId);
		
			SingleStudentDto singleStudentDto=new SingleStudentDto();
			optionalUser.ifPresent(User->singleStudentDto.setStudentDto(User.getStudentDto()));
			return singleStudentDto;
		
		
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
	@Override
	public FeeDto payFee(Long studentId, FeeDto feeDto) {
		Optional<User> optionalStudent=userRepository.findById(studentId);
		if(optionalStudent.isPresent())
		{
			Fee fee=new Fee();
			fee.setAmount(feeDto.getAmount());
			fee.setMonth(feeDto.getMonth());
			fee.setDescription(feeDto.getDescription());
			fee.setCreatedDate(feeDto.getCreatedDate());
			fee.setGivenBy(feeDto.getGivenBy());
			fee.setUser(optionalStudent.get());
			Fee paidFee=feeRepository.save(fee);
			FeeDto paidfeeDto=new FeeDto();
			paidfeeDto.setId(paidFee.getId());
			return paidfeeDto;
			
		}
		return null;
	}
	@Override
	public List<StudentLeaveDto> getAllAppliedLeaves() {
		return studentLeaveRepository.findAll().stream().map(StudentLeave::getStudentLeaveDto).collect(Collectors.toList());
// TODO Auto-generated method stub
		
	}
	@Override
	public StudentLeaveDto changeLeaveStatus(Long leaveId, String status) {
		Optional<StudentLeave> optionalStudentLeave=studentLeaveRepository.findById(leaveId);
		if(optionalStudentLeave.isPresent())
		{
			StudentLeave studentLeave=optionalStudentLeave.get();
			if(Objects.equals(status, "Approve")) {
				studentLeave.setStudentLeaveStatus(StudentLeaveStatus.Approved);
			}
			else
			{
				studentLeave.setStudentLeaveStatus(StudentLeaveStatus.Disapproved);
			}
			StudentLeave updatedStudentLeave=studentLeaveRepository.save(studentLeave);
			StudentLeaveDto updatedStudentLeaveDto=new StudentLeaveDto();
			updatedStudentLeaveDto.setId(updatedStudentLeave.getId());
			return updatedStudentLeaveDto;
		}
		return null;
	}
	@Override
	public TeacherDto postTeacher(TeacherDto teacherDto) {
		Teacher teacher=new Teacher();
		BeanUtils.copyProperties(teacherDto, teacher);
		Teacher createdTeacher=teacherRepository.save(teacher);
		TeacherDto createdTeacherDto=new TeacherDto();
		createdTeacherDto.setId(createdTeacher.getId());
		return createdTeacherDto;
		
	}
	@Override
	public List<TeacherDto> getAlllTeachers() {
		return teacherRepository.findAll().stream().map(Teacher::getTeacherDto).collect(Collectors.toList());
	}
	@Override
	public void deleteTeacher(Long teacherId) {
		// TODO Auto-generated method stub
		teacherRepository.deleteById(teacherId);
		
	}
	@Override
	public SingleTeacherDto getTeacherById(Long teacherId) {
		Optional<Teacher> optionalTeacher=teacherRepository.findById(teacherId);
		if(optionalTeacher.isPresent()) {
			SingleTeacherDto singleTeacherDto =new SingleTeacherDto();
			singleTeacherDto.setTeacherDto(optionalTeacher.get().getTeacherDto());
			return singleTeacherDto;
		}
		return null;
	}
	@Override
	public TeacherDto updateTeacher(Long teacherId, TeacherDto teacherDto) {
		Optional<Teacher> optionalTeacher=teacherRepository.findById(teacherId);
		if(optionalTeacher.isPresent()) {
		Teacher updateTeacher=optionalTeacher.get();
		updateTeacher.setName(teacherDto.getName());
		updateTeacher.setGender(teacherDto.getGender());
		updateTeacher.setDob(teacherDto.getDob());
		updateTeacher.setAddress(teacherDto.getAddress());
		updateTeacher.setDepartment(teacherDto.getDepartment());
		updateTeacher.setQualification(teacherDto.getQualification());
		Teacher updatedTeacher=teacherRepository.save(updateTeacher);
		TeacherDto updatedTeacherDto=new TeacherDto();
		
		updatedTeacherDto.setId(updateTeacher.getId());
		return updatedTeacherDto;
		}
		return null;
	}
	
	}
