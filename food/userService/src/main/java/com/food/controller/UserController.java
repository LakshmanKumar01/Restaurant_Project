package com.food.controller;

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

import com.food.entity.User;
import com.food.service.UserService;

@RestController // -> REST API
@RequestMapping("/api/users") // -> Is used to map URLs to controller methods
public class UserController {

	@Autowired // -> used for dependency injection
	private UserService userService;

	// new user registration

	@PostMapping("/register") // -> used to create new data/resources
	public User registerUser(@RequestBody User user) {
		return userService.registerUser(user);
	}

	// Get all users from database

	@GetMapping // -> used for fetch data from the server
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

	// Get UserById
	@GetMapping("/{id}")
	public User getUserById(@PathVariable Long id) {
		return userService.getUserById(id);
	}

	// Update User
	@PutMapping("/{id}")
	public User updateUser(@PathVariable Long id, @RequestBody User user) {
		return userService.updateUser(id, user);
	}

	// Delete User
	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		return "User deleted successfully";
	}

	// Get user by email
	@GetMapping("/email/{email}")
	public User getUserByEmail(@PathVariable String email) {
		return userService.getUserByEmail(email);
	}
}
