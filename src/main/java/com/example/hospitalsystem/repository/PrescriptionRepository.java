package com.example.hospitalsystem.repository;

import com.example.hospitalsystem.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

}