package com.example.app.repository;

import com.example.app.model.Characteristic;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface CharacteristicRepository extends JpaRepository<Characteristic, UUID> {
    Optional<Characteristic> findByName(String name);
    
    @Query("SELECT c FROM Characteristic c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Characteristic> searchByName(@Param("searchTerm") String searchTerm);
}