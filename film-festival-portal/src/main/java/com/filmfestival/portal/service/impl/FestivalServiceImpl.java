package com.filmfestival.portal.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.filmfestival.portal.exception.ResourceNotFoundException;
import com.filmfestival.portal.model.Festival;
import com.filmfestival.portal.repository.FestivalRepository;
import com.filmfestival.portal.service.FestivalService;

@Service
public class FestivalServiceImpl implements FestivalService {

    private final FestivalRepository festivalRepository;

    public FestivalServiceImpl(FestivalRepository festivalRepository) {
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
                .orElseThrow(() -> new ResourceNotFoundException("Festival not found"));
    }
}