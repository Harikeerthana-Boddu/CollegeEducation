package com.collegeeducation.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.collegeeducation.dto.TeacherDto;
import com.collegeeducation.service.HomeService;

import lombok.RequiredArgsConstructor;
@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")

public class HomeController {
	private final HomeService homeService;
	@GetMapping("/teachers")
	public ResponseEntity<List<TeacherDto>> getAllTeachers(){
		List<TeacherDto> allTeachers=homeService.getAllTeachers();
		return ResponseEntity.ok(allTeachers);						
	}
}
