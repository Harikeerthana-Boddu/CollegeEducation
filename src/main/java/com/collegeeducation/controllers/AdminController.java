package com.collegeeducation.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.collegeeducation.dto.FeeDto;
import com.collegeeducation.dto.SingleStudentDto;
import com.collegeeducation.dto.SingleTeacherDto;
import com.collegeeducation.dto.StudentDto;
import com.collegeeducation.dto.StudentLeaveDto;
import com.collegeeducation.dto.TeacherDto;
import com.collegeeducation.service.AdminService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")


@Tag(name="Admin API")

public class AdminController {
	private final AdminService adminService;
	public AdminController(AdminService adminService)
	{
		this.adminService=adminService;
	}
	@PostMapping("/student")
	
	public ResponseEntity<?> addStudent(@RequestBody StudentDto studentDto)
	{
		StudentDto  createdStudentDto=adminService.postStudent(studentDto);
		if(createdStudentDto==null)
		{
			return new ResponseEntity<>("Something went wrong", HttpStatus.BAD_REQUEST);
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(createdStudentDto);
	}
	@GetMapping("/students")
	public ResponseEntity<List<StudentDto>> getAllStudents(){
		List<StudentDto> allStudents=adminService.getAllStudents();
		return ResponseEntity.ok(allStudents);
	}
	@DeleteMapping("/student/{studentId}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Long studentId){
		adminService.deleteStudent(studentId);
		return ResponseEntity.noContent().build();
	}
	@GetMapping("/student/{studentId}")
	public ResponseEntity<SingleStudentDto> getStudentById(@PathVariable Long studentId){
		SingleStudentDto singleStudentDto=adminService.getStudentById(studentId);
		if(singleStudentDto==null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(singleStudentDto);
	}
@PutMapping("/student/{studentId}")
	
	public ResponseEntity<?> updateStudent(@PathVariable Long studentId,@RequestBody StudentDto studentDto)
	{
		StudentDto  createdStudentDto=adminService.updateStudent(studentId, studentDto);
		if(createdStudentDto==null)
		{
			return new ResponseEntity<>("Something went wrong", HttpStatus.BAD_REQUEST);
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(createdStudentDto);
	}
@PostMapping("/fee/{studentId}")

public ResponseEntity<?> payFee(@PathVariable Long studentId,@RequestBody FeeDto feeDto)
{
	FeeDto paidfeeDto=adminService.payFee(studentId,feeDto);
	if(paidfeeDto==null)
	{
		return new ResponseEntity<>("Something went wrong", HttpStatus.BAD_REQUEST);
	}
	return ResponseEntity.status(HttpStatus.CREATED).body(paidfeeDto);
}

@GetMapping("/leaves")
public ResponseEntity<List<StudentLeaveDto>> getAllAppliedLeaves()
{
	List<StudentLeaveDto> studentLeaveDtos=adminService.getAllAppliedLeaves();
	if(studentLeaveDtos==null)
	{
		return ResponseEntity.notFound().build();

	}
	return ResponseEntity.ok(studentLeaveDtos);
	
}

@GetMapping("/leaves/{leaveId}/{status}")
public ResponseEntity<?> changeLeaveStatus(@PathVariable Long leaveId, @PathVariable String status)
{
	StudentLeaveDto studentLeaveDto=adminService.changeLeaveStatus(leaveId,status);
	if(studentLeaveDto==null)
	{
		return new ResponseEntity<>("Something went wrong", HttpStatus.BAD_REQUEST);

	}
	return ResponseEntity.ok(studentLeaveDto);
	
}
@PostMapping("/teacher")

public ResponseEntity<?>  postTeacher(@RequestBody TeacherDto teacherDto)
{
	TeacherDto  createdTeacherDto=adminService.postTeacher(teacherDto);
	if(createdTeacherDto==null)
	{
		return new ResponseEntity<>("Something went wrong", HttpStatus.BAD_REQUEST);
	}
	return ResponseEntity.status(HttpStatus.CREATED).body(createdTeacherDto);
}

@GetMapping("/teachers")
public ResponseEntity<List<TeacherDto>> getAllTeachers(){
	List<TeacherDto> allTeachers=adminService.getAlllTeachers();
	return ResponseEntity.ok(allTeachers);
}
@DeleteMapping("/teacher/{teacherId}")
public ResponseEntity<Void> deleteTeacher(@PathVariable Long teacherId){
	adminService.deleteTeacher(teacherId);
	return ResponseEntity.noContent().build();
}

@GetMapping("/teacher/{teacherId}")
public ResponseEntity<SingleTeacherDto> getTeacherById(@PathVariable Long teacherId){
	SingleTeacherDto singleTeacherDto=adminService.getTeacherById(teacherId);
	if(singleTeacherDto==null)
	{
		return ResponseEntity.notFound().build();
	}
	return ResponseEntity.ok(singleTeacherDto);
}


@PutMapping("/teacher/{teacherId}")

public ResponseEntity<?> updateTeacher(@PathVariable Long teacherId,@RequestBody TeacherDto teacherDto)
{
	TeacherDto  createdTeacherDto=adminService.updateTeacher(teacherId, teacherDto);
	if(createdTeacherDto==null)
	{
		return new ResponseEntity<>("Something went wrong", HttpStatus.BAD_REQUEST);
	}
	return ResponseEntity.status(HttpStatus.CREATED).body(createdTeacherDto);
}
}
