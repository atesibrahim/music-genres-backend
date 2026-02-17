package com.example.app.service;

import com.example.app.dto.GenreDTO;
import com.example.app.exception.DuplicateResourceException;
import com.example.app.exception.InvalidInputException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.Genre;
import com.example.app.model.GenreArtist;
import com.example.app.model.GenreCharacteristic;
import com.example.app.model.GenreInstrument;
import com.example.app.model.GenreRelation;
import com.example.app.model.GenreTag;
import com.example.app.repository.ArtistRepository;
import com.example.app.repository.CharacteristicRepository;
import com.example.app.repository.GenreArtistRepository;
import com.example.app.repository.GenreCharacteristicRepository;
import com.example.app.repository.GenreInstrumentRepository;
import com.example.app.repository.GenreRelationRepository;
import com.example.app.repository.GenreRepository;
import com.example.app.repository.GenreTagRepository;
import com.example.app.repository.InstrumentRepository;
import com.example.app.repository.TagRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

public class GenreService {
    private final GenreRepository genreRepository;
    private final GenreArtistRepository genreArtistRepository;
    private final GenreCharacteristicRepository genreCharacteristicRepository;
    private final GenreTagRepository genreTagRepository;
    private final GenreInstrumentRepository genreInstrumentRepository;
    private final GenreRelationRepository genreRelationRepository;
    private final ArtistRepository artistRepository;
    private final CharacteristicRepository characteristicRepository;
    private final TagRepository tagRepository;
    private final InstrumentRepository instrumentRepository;

    public GenreService(
            GenreRepository genreRepository,
            GenreArtistRepository genreArtistRepository,
            GenreCharacteristicRepository genreCharacteristicRepository,
            GenreTagRepository genreTagRepository,
            GenreInstrumentRepository genreInstrumentRepository,
            GenreRelationRepository genreRelationRepository,
            ArtistRepository artistRepository,
            CharacteristicRepository characteristicRepository,
            TagRepository tagRepository,
            InstrumentRepository instrumentRepository) {
        this.genreRepository = genreRepository;
        this.genreArtistRepository = genreArtistRepository;
        this.genreCharacteristicRepository = genreCharacteristicRepository;
        this.genreTagRepository = genreTagRepository;
        this.genreInstrumentRepository = genreInstrumentRepository;
        this.genreRelationRepository = genreRelationRepository;
        this.artistRepository = artistRepository;
        this.characteristicRepository = characteristicRepository;
        this.tagRepository = tagRepository;
        this.instrumentRepository = instrumentRepository;
    }

    public GenreDTO createGenre(GenreDTO genreDTO) {
        if (genreDTO == null) {
            throw new InvalidInputException("Genre data cannot be null");
        }
        if (genreDTO.getName() == null || genreDTO.getName().trim().isEmpty()) {
            throw new InvalidInputException("Genre name cannot be null or empty");
        }

        Optional<Genre> existingGenre = genreRepository.findByName(genreDTO.getName());
        if (existingGenre.isPresent()) {
            throw new DuplicateResourceException("Genre with name '" + genreDTO.getName() + "' already exists");
        }

        Genre genre = new Genre();
        genre.setName(genreDTO.getName());
        genre.setDescription(genreDTO.getDescription());
        genre.setOriginCountry(genreDTO.getOriginCountry());
        genre.setFoundedYear(genreDTO.getFoundedYear());

        Genre savedGenre = genreRepository.save(genre);
        return convertToDTO(savedGenre);
    }

    public GenreDTO getGenreById(UUID id) {
        if (id == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + id));
        return convertToDTO(genre);
    }

    public List<GenreDTO> getAllGenres() {
        return genreRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    public GenreDTO updateGenre(UUID id, GenreDTO genreDTO) {
        if (id == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        if (genreDTO == null) {
            throw new InvalidInputException("Genre data cannot be null");
        }
        if (genreDTO.getName() != null && genreDTO.getName().trim().isEmpty()) {
            throw new InvalidInputException("Genre name cannot be empty");
        }

        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + id));

        if (genreDTO.getName() != null && !genreDTO.getName().equals(genre.getName())) {
            Optional<Genre> existingGenre = genreRepository.findByName(genreDTO.getName());
            if (existingGenre.isPresent()) {
                throw new DuplicateResourceException("Genre with name '" + genreDTO.getName() + "' already exists");
            }
            genre.setName(genreDTO.getName());
        }

        if (genreDTO.getDescription() != null) {
            genre.setDescription(genreDTO.getDescription());
        }
        if (genreDTO.getOriginCountry() != null) {
            genre.setOriginCountry(genreDTO.getOriginCountry());
        }
        if (genreDTO.getFoundedYear() != null) {
            genre.setFoundedYear(genreDTO.getFoundedYear());
        }

        Genre updatedGenre = genreRepository.save(genre);
        return convertToDTO(updatedGenre);
    }

    public void deleteGenre(UUID id) {
        if (id == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + id));

        genreArtistRepository.deleteAll(genreArtistRepository.findByGenreId(id));
        genreCharacteristicRepository.deleteAll(genreCharacteristicRepository.findByGenreId(id));
        genreTagRepository.deleteAll(genreTagRepository.findByGenreId(id));
        genreInstrumentRepository.deleteAll(genreInstrumentRepository.findByGenreId(id));
        genreRelationRepository.deleteAll(genreRelationRepository.findByGenreId(id));

        genreRepository.delete(genre);
    }

    public void addArtistToGenre(UUID genreId, UUID artistId, String role) {
        if (genreId == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        if (artistId == null) {
            throw new InvalidInputException("Artist ID cannot be null");
        }
        if (role == null || role.trim().isEmpty()) {
            throw new InvalidInputException("Role cannot be null or empty");
        }

        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + genreId));
        artistRepository.findById(artistId)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id: " + artistId));

        Optional<GenreArtist> existingRelation = genreArtistRepository.findByGenreIdAndArtistId(genreId, artistId);
        if (existingRelation.isPresent()) {
            throw new DuplicateResourceException("Artist already associated with this genre");
        }

        GenreArtist genreArtist = new GenreArtist();
        genreArtist.setGenreId(genreId);
        genreArtist.setArtistId(artistId);
        genreArtist.setRole(role);

        genreArtistRepository.save(genreArtist);
    }

    public void removeArtistFromGenre(UUID genreId, UUID artistId) {
        if (genreId == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        if (artistId == null) {
            throw new InvalidInputException("Artist ID cannot be null");
        }

        GenreArtist genreArtist = genreArtistRepository.findByGenreIdAndArtistId(genreId, artistId)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not associated with this genre"));

        genreArtistRepository.delete(genreArtist);
    }

    public void addCharacteristicToGenre(UUID genreId, UUID characteristicId, Integer intensityLevel) {
        if (genreId == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        if (characteristicId == null) {
            throw new InvalidInputException("Characteristic ID cannot be null");
        }

        genreRepository.findById(genreId)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + genreId));
        characteristicRepository.findById(characteristicId)
                .orElseThrow(() -> new ResourceNotFoundException("Characteristic not found with id: " + characteristicId));

        Optional<GenreCharacteristic> existingRelation = genreCharacteristicRepository.findByGenreIdAndCharacteristicId(genreId, characteristicId);
        if (existingRelation.isPresent()) {
            throw new DuplicateResourceException("Characteristic already associated with this genre");
        }

        GenreCharacteristic genreCharacteristic = new GenreCharacteristic();
        genreCharacteristic.setGenreId(genreId);
        genreCharacteristic.setCharacteristicId(characteristicId);
        genreCharacteristic.setIntensityLevel(intensityLevel);

        genreCharacteristicRepository.save(genreCharacteristic);
    }

    public void removeCharacteristicFromGenre(UUID genreId, UUID characteristicId) {
        if (genreId == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        if (characteristicId == null) {
            throw new InvalidInputException("Characteristic ID cannot be null");
        }

        GenreCharacteristic genreCharacteristic = genreCharacteristicRepository.findByGenreIdAndCharacteristicId(genreId, characteristicId)
                .orElseThrow(() -> new ResourceNotFoundException("Characteristic not associated with this genre"));

        genreCharacteristicRepository.delete(genreCharacteristic);
    }

    public void addTagToGenre(UUID genreId, UUID tagId) {
        if (genreId == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        if (tagId == null) {
            throw new InvalidInputException("Tag ID cannot be null");
        }

        genreRepository.findById(genreId)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + genreId));
        tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not found with id: " + tagId));

        Optional<GenreTag> existingRelation = genreTagRepository.findByGenreIdAndTagId(genreId, tagId);
        if (existingRelation.isPresent()) {
            throw new DuplicateResourceException("Tag already associated with this genre");
        }

        GenreTag genreTag = new GenreTag();
        genreTag.setGenreId(genreId);
        genreTag.setTagId(tagId);

        genreTagRepository.save(genreTag);
    }

    public void removeTagFromGenre(UUID genreId, UUID tagId) {
        if (genreId == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        if (tagId == null) {
            throw new InvalidInputException("Tag ID cannot be null");
        }

        GenreTag genreTag = genreTagRepository.findByGenreIdAndTagId(genreId, tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not associated with this genre"));

        genreTagRepository.delete(genreTag);
    }

    public void addInstrumentToGenre(UUID genreId, UUID instrumentId, String importance) {
        if (genreId == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        if (instrumentId == null) {
            throw new InvalidInputException("Instrument ID cannot be null");
        }

        genreRepository.findById(genreId)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + genreId));
        instrumentRepository.findById(instrumentId)
                .orElseThrow(() -> new ResourceNotFoundException("Instrument not found with id: " + instrumentId));

        Optional<GenreInstrument> existingRelation = genreInstrumentRepository.findByGenreIdAndInstrumentId(genreId, instrumentId);
        if (existingRelation.isPresent()) {
            throw new DuplicateResourceException("Instrument already associated with this genre");
        }

        GenreInstrument genreInstrument = new GenreInstrument();
        genreInstrument.setGenreId(genreId);
        genreInstrument.setInstrumentId(instrumentId);
        genreInstrument.setImportance(importance);

        genreInstrumentRepository.save(genreInstrument);
    }

    public void removeInstrumentFromGenre(UUID genreId, UUID instrumentId) {
        if (genreId == null) {
            throw new InvalidInputException("Genre ID cannot be null");
        }
        if (instrumentId == null) {
            throw new InvalidInputException("Instrument ID cannot be null");
        }

        GenreInstrument genreInstrument = genreInstrumentRepository.findByGenreIdAndInstrumentId(genreId, instrumentId)
                .orElseThrow(() -> new ResourceNotFoundException("Instrument not associated with this genre"));

        genreInstrumentRepository.delete(genreInstrument);
    }

    public void addParentGenre(UUID childGenreId, UUID parentGenreId) {
        if (childGenreId == null) {
            throw new InvalidInputException("Child genre ID cannot be null");
        }
        if (parentGenreId == null) {
            throw new InvalidInputException("Parent genre ID cannot be null");
        }
        if (childGenreId.equals(parentGenreId)) {
            throw new InvalidInputException("A genre cannot be its own parent");
        }

        genreRepository.findById(childGenreId)
                .orElseThrow(() -> new ResourceNotFoundException("Child genre not found with id: " + childGenreId));
        genreRepository.findById(parentGenreId)
                .orElseThrow