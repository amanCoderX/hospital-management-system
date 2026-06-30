package com.example.hospitalsystem.repository;

import com.example.hospitalsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}