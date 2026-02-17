package com.example.app.repository;

import com.example.app.model.GenreArtist;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface GenreArtistRepository extends JpaRepository<GenreArtist, UUID> {
    List<GenreArtist> findByGenreId(UUID genreId);
    
    List<GenreArtist> findByArtistId(UUID artistId);
    
    Optional<GenreArtist> findByGenreIdAndArtistId(UUID genreId, UUID artistId);
    
    @Query("SELECT ga FROM GenreArtist ga WHERE ga.genreId = :genreId AND ga.role = :role")
    List<GenreArtist> findByGenreIdAndRole(@Param("genreId") UUID genreId, @Param("role") String role);
}