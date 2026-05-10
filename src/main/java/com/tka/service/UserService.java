package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.entity.User;
import com.tka.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository repository;

//	public UserService(UserRepository repository) {
//		super();
//		this.repository = repository;
//	}

	public User saveUser(User user) {
		return repository.save(user);
	}

	public List<User> getAllUser() {
		return repository.findAll();
	}

	public User getUserById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public User UpdateUserById(Long id, User user) {
		User oldUser = repository.findById(id).orElse(null);

		if (oldUser != null) {

			oldUser.setUsername(user.getUsername());
			oldUser.setPassword(user.getPassword());
			oldUser.setEmail(user.getEmail());

			return repository.save(oldUser);
		}

		return null;

	}

	public String deleteById(Long id) {
		repository.deleteById(id);
		return "User deleted.... ";
	}

}
