package com.filmfestival.portal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmfestival.portal.enums.EntryStatus;
import com.filmfestival.portal.model.Entry;

public interface EntryRepository extends JpaRepository<Entry, Long> {

    List<Entry> findByFilmmakerId(Long filmmakerId);

    List<Entry> findByFestivalId(Long festivalId);

    List<Entry> findByStatus(EntryStatus status);
}