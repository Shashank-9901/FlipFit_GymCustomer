/**
 * 
 */
package com.czt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.czt.entity.GymCustomer;
import com.czt.entity.User;

/**
 * 
 */
@Repository
public interface GymCustomerRepository extends JpaRepository<GymCustomer, Long> {

	GymCustomer getCustomerByCustomerId(Long id);

	// Derived query method
	/*
	 * User findByUserNameAndRole(String userName, String role);
	 * 
	 * boolean existsByUserId(Long id);
	 * 
	 * boolean deleteByUserId(Long id);
	 */
}
