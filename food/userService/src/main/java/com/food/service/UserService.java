package com.food.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.food.entity.User;

@Service
public interface UserService {

	User registerUser(User user);

	List<User> getAllUsers();

	User updateUser(Long id, User user);

	User getUserById(Long id);

	void deleteUser(Long id);

	User getUserByEmail(String email);

}
