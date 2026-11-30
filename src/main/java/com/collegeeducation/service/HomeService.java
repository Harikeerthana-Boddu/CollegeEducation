package com.collegeeducation.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.collegeeducation.dto.TeacherDto;
import com.collegeeducation.entity.Teacher;
import com.collegeeducation.repository.TeacherRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class HomeService {
         
	private final TeacherRepository teacherRepository;
	public List<TeacherDto> getAllTeachers(){
		return teacherRepository.findAll().stream().map(Teacher::getTeacherDto).collect(Collectors.toList());
		
	}
}
