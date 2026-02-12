/**
 * 
 */
package com.czt.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.czt.entity.GymCustomer;
import com.czt.entity.User;
import com.czt.service.GymCustomerInterface;
import com.czt.service.GymCustomerService;
import com.czt.service.GymOwnerInterface;
import com.czt.service.GymOwnerService;

import jakarta.ws.rs.DELETE;

/**
 * 
 */
@RestController
@RequestMapping("/api/gymCustomer")
public class GymCustomerController {

	@Autowired
	private GymCustomerService gymCustomerService;
	
	@Autowired
	private GymOwnerService gymOwnerService;

	// method for first rest service
	@GetMapping("/lookup")
	public String helloRestService() {

		return "My first REST Service-->BOA";
	}

	@GetMapping("/getAllCustomers")
	public List<GymCustomer> getAllBooks() {
		return gymCustomerService.getAllCustomers();
	}
	
	@PostMapping("/createCustomer")
	public GymCustomer createCustomer(@RequestBody GymCustomer gymCustomer) {
		return gymCustomerService.createCustomer(gymCustomer);
	}
	
	@GetMapping("/getCustomerById/{id}")
	public GymCustomer getCustomerById(@PathVariable Long id) {
		return gymCustomerService.getCustomerById(id);
	}

	@PutMapping("/updateCustomer/{id}")
	public GymCustomer updateCustomer(@PathVariable Long id, @RequestBody GymCustomer updatedGymCustomer) {
		return gymCustomerService.updatedCustomer(id, updatedGymCustomer);

	}
	
	@GetMapping("/getAllGymCenter")
	public List getAllGymCenter() {
		return gymOwnerService.getAllGymCenter();
	}

	@DeleteMapping("/deleteCustomer/{id}")
	public void deleteCustomer(@PathVariable Long id) {
		 gymCustomerService.deleteCustomer(id);

	}

}
