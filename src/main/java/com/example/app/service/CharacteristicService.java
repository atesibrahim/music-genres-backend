package com.example.app.service;

import com.example.app.dto.GenreDTO;
import com.example.app.exception.ResourceAlreadyExistsException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.Genre;
import com.example.app.repository.GenreRepository;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class CharacteristicService {
    private final CharacteristicRepository characteristicRepository;
    
    public CharacteristicDTO.Response createCharacteristic(CharacteristicDTO.CreateRequest request) {
        log.info("Creating new characteristic: {}", request.getName());
        
        if (characteristicRepository.findByName(request.getName()).isPresent()) {
            log.warn("Characteristic with name {} already exists", request.getName());
            throw new ResourceAlreadyExistsException("Characteristic with name '" + request.getName() + "' already exists");
        }
        
        Characteristic characteristic = Characteristic.builder()
            .name(request.getName())
            .description(request.getDescription())
            .characteristicType(request.getCharacteristicType())
            .build();
        
        characteristic = characteristicRepository.save(characteristic);
        log.info("Characteristic created successfully with id: {}", characteristic.getId());
        return mapToResponse(characteristic);
    }
    
    @Transactional(readOnly = true)
    public CharacteristicDTO.Response getCharacteristicById(UUID id) {
        log.