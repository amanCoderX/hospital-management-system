package com.example.hospitalsystem.service;

import com.example.hospitalsystem.model.Nurse;
import com.example.hospitalsystem.repository.NurseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NurseService {

    private final NurseRepository nurseRepository;

    public NurseService(NurseRepository nurseRepository) {
        this.nurseRepository = nurseRepository;
    }

    // Register Nurse
    public Nurse registerNurse(Nurse nurse) {
        return nurseRepository.save(nurse);
    }

    // Get All Nurses
    public List<Nurse> getAllNurses() {
        return nurseRepository.findAll();
    }

    // Get Nurse By ID
    public Nurse getNurseById(Long id) {
        return nurseRepository.findById(id).orElse(null);
    }

    // Delete Nurse
    public void deleteNurse(Long id) {
        nurseRepository.deleteById(id);
    }
}