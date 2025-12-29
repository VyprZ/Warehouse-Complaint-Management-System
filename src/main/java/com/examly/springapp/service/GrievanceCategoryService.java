package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import java.util.List;

public interface GrievanceCategoryService {
    GrievanceCategory addGrievanceCategory(GrievanceCategory grievanceCategory);
    List<GrievanceCategory> getAllGrievanceCategories();
    GrievanceCategory getGrievanceCategoryById(int id);
    GrievanceCategory updateGrievanceCategory(int id, GrievanceCategory grievanceCategory);
    boolean deleteGrievanceCategory(int id);
    List<GrievanceCategory> searchCategories(String keyword);
}