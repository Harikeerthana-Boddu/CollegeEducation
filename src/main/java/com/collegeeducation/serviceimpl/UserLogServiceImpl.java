package com.collegeeducation.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.collegeeducation.entity.User;
import com.collegeeducation.exception.UserNotFoundException;
import com.collegeeducation.repository.UserRepository;
import com.collegeeducation.service.UserLogService;


@Service

public class UserLogServiceImpl implements UserLogService{
	@Autowired
	private UserRepository userRepo;
	
	
	
	public User logInCustomer(String name, String password) {
		return userRepo.findByNameAndPassword(name, password)
				.orElseThrow(() -> new UserNotFoundException("User not available"));
	}
	
	@Override
	public User logOutCustomer(String logoutMsg) {
        // Fetching the current logged-in customer is a simplified representation here. 
        User currentUser = userRepo.findById((long) 1).orElse(null); // Assuming ID is 1 for the current customer.

        if ("yes".equalsIgnoreCase(logoutMsg) && currentUser != null) {
            currentUser.setLogoutMsg("Logged out successfully");
            userRepo.save(currentUser);
        }

        return currentUser;
    }
	
}
