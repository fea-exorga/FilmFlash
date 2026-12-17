package com.filmfestival.portal.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.filmfestival.portal.model.Festival;
import com.filmfestival.portal.service.FestivalService;

@RestController                                       // marks this class as a REST controller
@RequestMapping("/api/festivals")                     // marks the base URL for all endpoints
public class FestivalController {

    private final FestivalService festivalService;

    public FestivalController(FestivalService festivalService) {
        this.festivalService = festivalService;
    }

    @PostMapping                                                                      // handles post requests
    public Festival createFestival(@RequestBody Festival festival) {                  // converts the json request body into java object
        return festivalService.createFestival(festival);
    }

    @GetMapping                                                                       // handles get requests
    public List<Festival> getAllFestivals() {
        return festivalService.getAllFestivals();
    }

    @GetMapping("/{id}")
    public Festival getFestivalById(@PathVariable Long id) {                         // variable from the url 
        return festivalService.getFestivalById(id);
    }
}