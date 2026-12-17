package com.filmfestival.portal.service.impl;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.filmfestival.portal.model.Festival;
import com.filmfestival.portal.service.FestivalService;

@Service
public class FestivalServiceImpl implements FestivalService {

    private final JpaRepository<Festival, Long> festivalRepository;

    public FestivalServiceImpl(JpaRepository<Festival, Long> festivalRepository) {
        this.festivalRepository = festivalRepository;
    }

    @Override
    public Festival createFestival(Festival festival) {
        return festivalRepository.save(festival);
    }

    @Override
    public List<Festival> getAllFestivals() {
        return festivalRepository.findAll();
    }

    @Override
    public Festival getFestivalById(Long id) {
        return festivalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Festival not found"));
    }
}