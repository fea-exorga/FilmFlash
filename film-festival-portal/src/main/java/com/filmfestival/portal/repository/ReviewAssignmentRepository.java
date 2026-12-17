package com.filmfestival.portal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmfestival.portal.model.ReviewAssignment;

public interface ReviewAssignmentRepository
        extends JpaRepository<ReviewAssignment, Long> {

    List<ReviewAssignment> findByReviewerId(Long reviewerId);

    List<ReviewAssignment> findByEntryId(Long entryId);

    boolean existsByEntryIdAndReviewerId(Long entryId, Long reviewerId);
}