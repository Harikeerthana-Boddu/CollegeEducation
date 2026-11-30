package com.collegeeducation.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.collegeeducation.entity.User;
import com.collegeeducation.enums.UserRole;
@Repository

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findFirstByEmail(String email);

	List<User> findAllByRole(UserRole userRole);
	 Optional<User> findByNameAndPassword(String name, String password);

	
	 
;
}
