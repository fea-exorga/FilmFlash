
package com.filmfestival.portal.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.filmfestival.portal.model.ReviewAssignment;
import com.filmfestival.portal.service.ReviewAssignmentService;

@RestController
@RequestMapping("/api/reviews")
public class ReviewAssignmentController {

    private final ReviewAssignmentService reviewAssignmentService;

    public ReviewAssignmentController(ReviewAssignmentService reviewAssignmentService) {
        this.reviewAssignmentService = reviewAssignmentService;
    }

    @PostMapping
    public ReviewAssignment createAssignment(@RequestBody ReviewAssignment assignment) {
        return reviewAssignmentService.createAssignment(assignment);
    }

    @GetMapping
    public List<ReviewAssignment> getAllAssignments() {
        return reviewAssignmentService.getAllAssignments();
    }

    @GetMapping("/{id}")
    public ReviewAssignment getAssignmentById(@PathVariable Long id) {
        return reviewAssignmentService.getAssignmentById(id);
    }
}
