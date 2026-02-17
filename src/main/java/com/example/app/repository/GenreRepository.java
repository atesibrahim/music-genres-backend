package com.example.app.repository;

import com.example.app.model.Genre;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface GenreRepository extends JpaRepository<Genre, UUID> {
    Optional<Genre> findByName(String name);
    
    @Query("SELECT g FROM Genre g WHERE LOWER(g.name) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Genre> searchByName(@Param("searchTerm") String searchTerm);
    
    @Query("SELECT g FROM Genre g WHERE g.originCountry = :country")
    List<Genre> findByOriginCountry(@Param("country") String country);
    
    @Query("SELECT g FROM Genre g WHERE g.foundedYear >= :startYear AND g.foundedYear <= :endYear")
    List<Genre> findByFoundedYearBetween(@Param("startYear") Integer startYear, @Param("endYear") Integer endYear);
}