package com.filmfestival.portal.service.impl;

import com.filmfestival.portal.model.Entry;
import com.filmfestival.portal.repository.EntryRepository;
import com.filmfestival.portal.service.EntryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntryServiceImpl implements EntryService {

    private final EntryRepository entryRepository;

    public EntryServiceImpl(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    @Override
    public Entry createEntry(Entry entry) {
        return entryRepository.save(entry);
    }

    @Override
    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }

    @Override
    public Entry getEntryById(Long id) {
        return entryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entry not found"));
    }
}