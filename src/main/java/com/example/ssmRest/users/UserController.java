package com.example.ssmRest.users;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ssmRest.exception.ResourceNotFoundException;



@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api")
public class UserController {

	@Autowired
	UserRepository userRepository;
	
	@GetMapping("/users")
	public List<UserModel> getAllUsers() {
		return userRepository.findAll();
	}
	
	@GetMapping("/users/{uuid}")
	public UserModel getUserByUuid(String uuid) {
		return userRepository.findByUuid(uuid);
	}
	

	@PostMapping("/users")
	public UserModel addUser(@RequestBody UserModel newUser) {
		return userRepository.save(newUser);

	}
		
	@PutMapping("/users/{id}")
	public ResponseEntity<UserModel> updateUser(
			@PathVariable(value = "id") Long userId,
			@RequestBody UserModel userDetails) throws ResourceNotFoundException{
		UserModel user= userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("Not found User with id = " + userId));
		user.setEmail(userDetails.getEmail());
		user.setPassword(userDetails.getPassword());
		final UserModel updatedUser = userRepository.save(user);
		return ResponseEntity.ok(updatedUser);
	}
		
	@DeleteMapping("/users/{id}")
	public Map<String, Boolean> deleteMap(
			@PathVariable(value = "id") Long userId) throws ResourceNotFoundException {
		UserModel user = userRepository.findById(userId)
		        .orElseThrow(() -> new ResourceNotFoundException("User not found :: " + userId));

		userRepository.delete(user);
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		return response;
	}
	
}
