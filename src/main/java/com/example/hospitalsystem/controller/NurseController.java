package com.example.hospitalsystem.controller;

import com.example.hospitalsystem.model.Nurse;
import com.example.hospitalsystem.service.NurseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nurses")
public class NurseController {

    private final NurseService nurseService;

    public NurseController(NurseService nurseService) {
        this.nurseService = nurseService;
    }

    // Register Nurse
    @PostMapping
    public Nurse registerNurse(@RequestBody Nurse nurse) {
        return nurseService.registerNurse(nurse);
    }

    // Get All Nurses
    @GetMapping
    public List<Nurse> getAllNurses() {
        return nurseService.getAllNurses();
    }

    // Get Nurse By ID
    @GetMapping("/{id}")
    public Nurse getNurseById(@PathVariable Long id) {
        return nurseService.getNurseById(id);
    }

    // Delete Nurse
    @DeleteMapping("/{id}")
    public String deleteNurse(@PathVariable Long id) {
        nurseService.deleteNurse(id);
        return "Nurse deleted successfully";
    }
}