/**
 * 
 */
package com.czt.service;

import java.util.List;

import com.czt.entity.GymCustomer;
import com.czt.entity.User;



/**
 * 
 */
public interface GymCustomerInterface {
	public void viewprofile();

	public void newGymInformation();

	public void bookSlots();

	public void viewBooking();
	
	public List<GymCustomer> getAllCustomers();

	public GymCustomer createCustomer(GymCustomer gymCustomer);

	public GymCustomer getCustomerById(Long id);

	public GymCustomer updatedCustomer(Long id, GymCustomer updatedGymCustomer);
	
	public void deleteCustomer(Long id);
}
