package com.ketlyn.usuarios.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ketlyn.usuarios.domain.address.Address;
import com.ketlyn.usuarios.domain.user.User;
import com.ketlyn.usuarios.repositories.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository repository;
	
	@Autowired
	private CepService cepService;
	
	public User findUserById(Long id) throws Exception {
		return this.repository.findById(id).orElseThrow(() -> new Exception("User not found"));
	}
	
	public User createUser(User user) {
		validateAddresses(user);
		
		if (user.getAddresses() != null) {
            for (Address address : user.getAddresses()) {
                address.setUser(user);
            }
        }
		return this.repository.save(user);
	}
	
	public List<User> getAllUsers(){
		return this.repository.findAll();
	}
	
	public void saveUser(User user) {
		validateAddresses(user);
		
		if (user.getAddresses() != null) {
            for (Address address : user.getAddresses()) {
                address.setUser(user);
            }
        }
		this.repository.save(user);
	}
	
	public void deleteUser(Long id) {
		this.repository.deleteById(id);
	}
	
	public List<User> findAllUsers() {
		return this.repository.findAll();
	}
	
	public User updateUser(Long userId, User userDetails) throws Exception {
	    User existingUser = this.findUserById(userId);

	    validateAddresses(userDetails);

	    existingUser.setName(userDetails.getName());
	    existingUser.setEmail(userDetails.getEmail());
	    existingUser.setPhone(userDetails.getPhone());

	    existingUser.getAddresses().clear();

	    if (userDetails.getAddresses() != null) {
	        for (Address newAddress : userDetails.getAddresses()) {
	            existingUser.addAddress(newAddress);
	        }
	    }

	    return this.repository.save(existingUser);
	}
	
	private void validateAddresses(User user) {
		if (user.getAddresses() != null) {
			for (Address address : user.getAddresses()) {
				if (!cepService.validCep(address.getCep())) {
					System.out.println(cepService.validCep(address.getCep()));
					throw new IllegalArgumentException("CEP inválido: " + address.getCep());
				}
			}
		}
	}
}
