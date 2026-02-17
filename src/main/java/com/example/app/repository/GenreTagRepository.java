package com.example.app.repository;

import com.example.app.model.GenreTag;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface GenreTagRepository extends JpaRepository<GenreTag, UUID> {
    List<GenreTag> findByGenreId(UUID genreId);
    
    List<GenreTag> findByTagId(UUID tagId);
    
    Optional<GenreTag> findByGenreIdAndTagId(UUID genreId, UUID tagId);
}