package com.example.app.repository;

import com.example.app.model.GenreCharacteristic;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface GenreCharacteristicRepository extends JpaRepository<GenreCharacteristic, UUID> {
    List<GenreCharacteristic> findByGenreId(UUID genreId);
    
    List<GenreCharacteristic> findByCharacteristicId(UUID characteristicId);
    
    Optional<GenreCharacteristic> findByGenreIdAndCharacteristicId(UUID genreId, UUID characteristicId);
    
    @Query("SELECT gc FROM GenreCharacteristic gc WHERE gc.genreId = :genreId ORDER BY gc.intensityLevel DESC NULLS LAST")
    List<GenreCharacteristic> findByGenreIdOrderByIntensity(@Param("genreId") UUID genreId);
}