package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import java.util.List;

public interface GrievanceService {
    
    // Create
    Grievance addGrievance(Grievance grievance);
    
    // Read
    List<Grievance> getAllGrievances();
    Grievance getGrievanceById(int id);
    
    // Update
    Grievance updateGrievance(int id, Grievance grievance);
    
    // Delete
    boolean deleteGrievance(int id);
}