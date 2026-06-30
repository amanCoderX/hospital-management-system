package com.example.hospitalsystem.repository;

import com.example.hospitalsystem.model.Nurse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NurseRepository extends JpaRepository<Nurse, Long> {

}