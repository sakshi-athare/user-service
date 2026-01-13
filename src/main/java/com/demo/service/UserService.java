package com.demo.service;

import java.util.Optional;

import com.demo.entity.User;

public interface UserService {
	
	
	public User addUser(User user);
	public Optional<User> getUserById(int id);

}
