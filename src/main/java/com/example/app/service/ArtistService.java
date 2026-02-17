package com.example.app.service;

import com.example.app.exception.DuplicateResourceException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.Artist;
import com.example.app.repository.ArtistRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class ArtistService {
    
    private final ArtistRepository artistRepository;

    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public Artist createArtist(Artist artist) {
        if (artistRepository.findByName(artist.getName()).isPresent()) {
            throw new DuplicateResourceException("Artist with name '" + artist.getName() + "' already exists");
        }
        return artistRepository.save(artist);
    }

    public Artist getArtistById(UUID id) {
        return artistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id: " + id));
    }

    public List<Artist> getAllArtists() {
        return artistRepository.findAll();
    }

    public Artist updateArtist(UUID id, Artist artistDetails) {
        Artist artist = getArtistById(id);
        
        if (artistDetails.getName() != null && !artistDetails.getName().equals(artist.getName())) {
            if (artistRepository.findByName(artistDetails.getName()).isPresent()) {
                throw new DuplicateResourceException("Artist with name '" + artistDetails.getName() + "' already exists");
            }
            artist.setName(artistDetails.getName());
        }
        
        if (artistDetails.getBiography() != null) {
            artist.setBiography(artistDetails.getBiography());
        }
        if (artistDetails.getOriginCountry() != null) {
            artist.setOriginCountry(artistDetails.getOriginCountry());
        }
        if (artistDetails.getBirthYear() != null) {
            artist.setBirthYear(artistDetails.getBirthYear());
        }
        
        return artistRepository.save(artist);
    }

    public void deleteArtist(UUID id) {
        Artist artist = getArtistById(id);
        artistRepository.delete(artist);
    }
}