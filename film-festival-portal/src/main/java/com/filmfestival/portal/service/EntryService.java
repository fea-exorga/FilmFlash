package com.filmfestival.portal.service;

import java.util.List;

import com.filmfestival.portal.model.Entry;

public interface EntryService {
    Entry createEntry(Entry entry);
    List<Entry> getAllEntries();
    Entry getEntryById(Long id);
}