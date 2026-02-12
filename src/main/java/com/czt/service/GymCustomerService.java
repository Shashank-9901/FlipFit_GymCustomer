/**
 * 
 */
package com.czt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.czt.entity.GymCustomer;
import com.czt.entity.User;
import com.czt.repository.GymCustomerRepository;
import com.dao.exception.UserAlreadyExistsException;


/**
 * 
 */
@Service
public class GymCustomerService implements GymCustomerInterface{
	
	@Autowired
	private final GymCustomerRepository gymCustomerRepository;
	
	
	
	public GymCustomerService(GymCustomerRepository gymCustomerRepository) {
		this.gymCustomerRepository = gymCustomerRepository;
	}
	
	@Override
	public void viewprofile() {
	}
	@Override
	public void newGymInformation() {
	}
	@Override
	public void bookSlots() {
	}
	@Override
	public void viewBooking() {
	}
	
	@Override
	public List<GymCustomer> getAllCustomers() {
		return gymCustomerRepository.findAll();
	}

	@Override
	public GymCustomer createCustomer(GymCustomer gymCustomer) {
		// TODO Auto-generated method stub
		
		return gymCustomerRepository.save(gymCustomer);
	}

	@Override
	public GymCustomer getCustomerById(Long id) {
		// TODO Auto-generated method stub
		return gymCustomerRepository.getCustomerByCustomerId(id);
	}

	@Override
	public GymCustomer updatedCustomer(Long id, GymCustomer updatedGymCustomer) {
		// TODO Auto-generated method stub
		if (gymCustomerRepository.existsById(id)) {
			updatedGymCustomer.setCustomerId(id);
			return gymCustomerRepository.save(updatedGymCustomer);
		}
		return null;
	}

	@Override
	public void  deleteCustomer(Long id) {
	       gymCustomerRepository.deleteById(id);
		// TODO Auto-generated method stub
		
	}	
	
}

