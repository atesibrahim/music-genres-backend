package com.example.app.repository;

import com.example.app.model.GenreInstrument;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface GenreInstrumentRepository extends JpaRepository<GenreInstrument, UUID> {
    List<GenreInstrument> findByGenreId(UUID genreId);
    
    List<GenreInstrument> findByInstrumentId(UUID instrumentId);
    
    Optional<GenreInstrument> findByGenreIdAndInstrumentId(UUID genreId, UUID instrumentId);
    
    @Query("SELECT gi FROM GenreInstrument gi WHERE gi.genreId = :genreId ORDER BY gi.prominence DESC NULLS LAST")
    List<GenreInstrument> findByGenreIdOrderByProminence(@Param("genreId") UUID genreId);
}