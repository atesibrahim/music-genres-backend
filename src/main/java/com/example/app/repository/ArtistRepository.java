package com.example.app.repository;

import com.example.app.model.Artist;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface ArtistRepository extends JpaRepository<Artist, UUID> {
    Optional<Artist> findByName(String name);
    
    List<Artist> findByIsActiveTrue();
    
    @Query("SELECT a FROM Artist a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Artist> searchByName(@Param("searchTerm") String searchTerm);
    
    @Query("SELECT a FROM Artist a WHERE a.originCountry = :country AND a.isActive = true")
    List<Artist> findByCountry(@Param("country") String country);
    
    @Query("SELECT a FROM Artist a WHERE a.birthYear <= :year AND (a.deathYear IS NULL OR a.deathYear >= :year)")
    List<Artist> findActiveInYear(@Param("year") Integer year);
}