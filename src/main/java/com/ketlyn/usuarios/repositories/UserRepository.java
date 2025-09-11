package com.ketlyn.usuarios.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ketlyn.usuarios.domain.user.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
}
