package com.stu.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stu.model.User;

public interface UserRepository extends JpaRepository<User, Long>
{
	Optional<User> findByUsername(String username);
	boolean existsByUsername(String username);
}
