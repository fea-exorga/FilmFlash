package com.filmfestival.portal.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.filmfestival.portal.exception.ResourceNotFoundException;
import com.filmfestival.portal.model.ReviewAssignment;
import com.filmfestival.portal.repository.ReviewAssignmentRepository;
import com.filmfestival.portal.service.ReviewAssignmentService;

@Service
public class ReviewAssignmentServiceImpl implements ReviewAssignmentService {

    private final ReviewAssignmentRepository assignmentRepository;

    public ReviewAssignmentServiceImpl(ReviewAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @Override
    public ReviewAssignment createAssignment(ReviewAssignment assignment) {
        return assignmentRepository.save(assignment);
    }

    @Override
    public List<ReviewAssignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    @Override
    public ReviewAssignment getAssignmentById(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review assignment not found"));
    }
}