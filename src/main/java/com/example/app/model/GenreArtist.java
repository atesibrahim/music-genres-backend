package com.example.app.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

public class GenreArtist {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;
    
    @Column(name = "genre_id", nullable = false)
    private UUID genreId;
    
    @Column(name = "artist_id", nullable = false)
    private UUID artistId;
    
    @Column(name = "role")
    private String role;
    
    @Column(name = "contribution_description", columnDefinition = "TEXT")
    private String contributionDescription;
    
    @Column(name = "start_year")
    private Integer startYear;
    
    @Column(name = "end_year")
    private Integer endYear;
    
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genre_id", insertable = false, updatable = false)
    private Genre genre;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id", insertable = false, updatable = false)
    private Artist artist;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }
}