
package com.filmfestival.portal.service;

import java.util.List;
import com.filmfestival.portal.model.ReviewAssignment;

public interface ReviewAssignmentService {

    ReviewAssignment createAssignment(ReviewAssignment assignment);

    List<ReviewAssignment> getAllAssignments();

    ReviewAssignment getAssignmentById(Long id);
}
