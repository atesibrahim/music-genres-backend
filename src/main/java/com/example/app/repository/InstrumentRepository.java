package com.example.app.repository;

import com.example.app.model.Instrument;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface InstrumentRepository extends JpaRepository<Instrument, UUID> {
    Optional<Instrument> findByName(String name);
    
    @Query("SELECT i FROM Instrument i WHERE LOWER(i.name) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Instrument> searchByName(@Param("searchTerm") String searchTerm);
    
    @Query("SELECT i FROM Instrument i WHERE i.category = :category")
    List<Instrument> findByCategory(@Param("category") String category);
}