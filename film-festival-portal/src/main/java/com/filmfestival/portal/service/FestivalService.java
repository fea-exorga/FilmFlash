package com.filmfestival.portal.service;

import java.util.List;

import com.filmfestival.portal.model.Festival;

public interface FestivalService {
    Festival createFestival(Festival festival);
    List<Festival> getAllFestivals();
    Festival getFestivalById(Long id);
}