package com.filmfestival.portal.model;

import com.filmfestival.portal.enums.EntryStatus;
import com.filmfestival.portal.enums.DecisionStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "entries")
public class Entry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    private String category;

    private String screeningUrl;

    private String posterUrl;

    @Enumerated(EnumType.STRING)
    private EntryStatus status = EntryStatus.DRAFT;

    @Enumerated(EnumType.STRING)
    private DecisionStatus decisionStatus = DecisionStatus.PENDING;

    private boolean decisionPublished = false;

    // Many entries can belong to one filmmaker
    @ManyToOne
    @JoinColumn(name = "filmmaker_id", nullable = false)     //specifies foreign key column in entries table
    private User filmmaker;

    @ManyToOne
    @JoinColumn(name = "festival_id", nullable = false)
    private Festival festival;
    
    // Default constructor
    public Entry() {
    }

    // getters and setters using your IDE
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public String getScreeningUrl() {
        return screeningUrl;
    }
    public void setScreeningUrl(String screeningUrl) {
        this.screeningUrl = screeningUrl;
    }
    public String getPosterUrl() {
        return posterUrl;
    }
    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }
    public EntryStatus getStatus() {
        return status;
    }
    public void setStatus(EntryStatus status) {
        this.status = status;
    }
    public DecisionStatus getDecisionStatus() {
        return decisionStatus;
    }
    public void setDecisionStatus(DecisionStatus decisionStatus) {
        this.decisionStatus = decisionStatus;
    }
    public boolean isDecisionPublished() {
        return decisionPublished;
    }
    public void setDecisionPublished(boolean decisionPublished) {
        this.decisionPublished = decisionPublished;
    }
    public User getFilmmaker() {
        return filmmaker;
    }
    public void setFilmmaker(User filmmaker) {
        this.filmmaker = filmmaker;
    }
    public Festival getFestival() {
        return festival;
    }
    public void setFestival(Festival festival) {
        this.festival = festival;
    }
}