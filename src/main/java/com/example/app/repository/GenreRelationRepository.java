package com.example.app.repository;

import com.example.app.model.GenreRelation;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface GenreRelationRepository extends JpaRepository<GenreRelation, UUID> {
    List<GenreRelation> findByParentGenreId(UUID parentGenreId);
    
    List<GenreRelation> findByChildGenreId(UUID childGenreId);
    
    Optional<GenreRelation> findByParentGenreIdAndChildGenreId(UUID parentGenreId, UUID childGenreId);
    
    @Query("SELECT gr FROM GenreRelation gr WHERE gr.parentGenreId = :genreId OR gr.childGenreId = :genreId")
    List<GenreRelation> findRelatedGenres(@Param("genreId") UUID genreId);
}