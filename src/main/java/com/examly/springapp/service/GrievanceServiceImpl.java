package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    @Autowired
    private GrievanceRepository grievanceRepository;

    @Override
    public Grievance addGrievance(Grievance grievance) {
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> getAllGrievances() {
        return grievanceRepository.findAll();
    }

    @Override
    public Grievance getGrievanceById(int id) {
        Optional<Grievance> grievance = grievanceRepository.findById(id);
        return grievance.orElse(null); 
    }

    @Override
    public Grievance updateGrievance(int id, Grievance grievance) {
        if (grievanceRepository.existsById(id)) {
            grievance.setGrievanceId(id); 
            return grievanceRepository.save(grievance);
        }
        return null;
    }

    @Override
    public boolean deleteGrievance(int id) {
        if (grievanceRepository.existsById(id)) {
            grievanceRepository.deleteById(id);
            return true;
        }
        return false;
    }
}