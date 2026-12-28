package com.lovepreet.hospital.service;

import com.lovepreet.hospital.entity.Doctor;
import com.lovepreet.hospital.exception.ResourceNotFoundException;
import com.lovepreet.hospital.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository repository;
    public DoctorService(DoctorRepository repository) { this.repository = repository; }
    public Doctor add(Doctor doctor) { return repository.save(doctor); }
    public List<Doctor> getAll() { return repository.findAll(); }
    public List<Doctor> getByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department.trim());
    }
    public Doctor getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResourceNotFoundException("Doctor not found with ID: " + id));
    }
}
