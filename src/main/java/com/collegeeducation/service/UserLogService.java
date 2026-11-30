package com.collegeeducation.service;

import com.collegeeducation.entity.User;

public interface UserLogService {
	public User logInCustomer(String name, String password);
	public User logOutCustomer(String logoutMsg);

}
