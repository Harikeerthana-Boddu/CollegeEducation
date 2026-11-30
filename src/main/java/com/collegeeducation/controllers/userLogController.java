package com.collegeeducation.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.collegeeducation.entity.User;
import com.collegeeducation.exception.UserNotFoundException;
import com.collegeeducation.service.StudentService;
import com.collegeeducation.service.UserLogService;




@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/user")
public class userLogController {
	
	@Autowired
	private StudentService userServ;
	
	@Autowired
	private UserLogService userlogServ;
	
	@PostMapping("/customer")
    public ResponseEntity<String> registerCustomer(@RequestParam String name, @RequestParam String password) {
        try {
        	userlogServ.logInCustomer(name, password);
            return ResponseEntity.ok("Logged in successfully");
        } catch (UserNotFoundException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
	
	@GetMapping("/customer/logout/{logoutMsg}")
    public String handleLogout(@PathVariable String logoutMsg) {
        User customer = userlogServ.logOutCustomer(logoutMsg);
        if ("yes".equalsIgnoreCase(logoutMsg) && customer != null && "Logged out successfully".equals(customer.getLogoutMsg())) {
            return "Logged out successfully";
        }
        return "Failed to logout";
    }

}
