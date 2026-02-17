package com.example.app.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

public class GenreInstrument {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;
    
    @Column(name = "genre_id", nullable = false)
    private UUID genreId;
    
    @Column(name = "instrument_id", nullable = false)
    private UUID instrumentId;
    
    @Column(name = "importance_level")
    private Integer importanceLevel;
    
    @Column(name = "usage_description", columnDefinition = "TEXT")
    private String usageDescription;
    
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genre_id", insertable = false, updatable = false)
    private Genre genre;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instrument_id", insertable = false, updatable = false)
    private Instrument instrument;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }
}