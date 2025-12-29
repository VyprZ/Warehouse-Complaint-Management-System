package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository categoryRepository;

    @Override
    public GrievanceCategory addGrievanceCategory(GrievanceCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllGrievanceCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public GrievanceCategory getGrievanceCategoryById(int id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @Override
    public GrievanceCategory updateGrievanceCategory(int id, GrievanceCategory category) {
        if (categoryRepository.existsById(id)) {
            category.setCategoryId(id);
            return categoryRepository.save(category);
        }
        return null;
    }

    @Override
    public boolean deleteGrievanceCategory(int id) {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<GrievanceCategory> searchCategories(String keyword) {
        return categoryRepository.findByCategoryNameContainingIgnoreCase(keyword);
    }
}