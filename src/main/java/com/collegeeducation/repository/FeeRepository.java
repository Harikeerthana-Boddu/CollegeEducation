package com.collegeeducation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.collegeeducation.entity.Fee;

@Repository
public interface FeeRepository extends JpaRepository<Fee, Long> {

}
