package com.example.app.service;

import com.example.app.dto.TagDTO;
import com.example.app.exception.DuplicateResourceException;
import com.example.app.exception.InvalidInputException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.Tag;
import com.example.app.repository.TagRepository;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class TagService {
    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public TagDTO createTag(TagDTO tagDTO) {
        if (tagDTO == null) {
            throw new InvalidInputException("Tag data cannot be null");
        }
        if (tagDTO.getName() == null || tagDTO.getName().trim().isEmpty()) {
            throw new InvalidInputException("Tag name cannot be blank");
        }
        
        if (tagRepository.findByName(tagDTO.getName()).isPresent()) {
            throw new DuplicateResourceException("Tag with name '" + tagDTO.getName() + "' already exists");
        }

        Tag tag = new Tag(tagDTO.getName(), tagDTO.getCategory());
        Tag savedTag = tagRepository.save(tag);
        return convertToDTO(savedTag);
    }

    public TagDTO getTagById(UUID id) {
        if (id == null) {
            throw new InvalidInputException("Tag ID cannot be null");
        }
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not found with id: " + id));
        return convertToDTO(tag);
    }

    public List<TagDTO> getAllTags() {
        return tagRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TagDTO updateTag(UUID id, TagDTO tagDTO) {
        if (id == null) {
            throw new InvalidInputException("Tag ID cannot be null");
        }
        if (tagDTO == null) {
            throw new InvalidInputException("Tag data cannot be null");
        }
        if (tagDTO.getName() == null || tagDTO.getName().trim().isEmpty()) {
            throw new InvalidInputException("Tag name cannot be blank");
        }

        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not found with id: " + id));

        if (!tag.getName().equals(tagDTO.getName()) && tagRepository.findByName(tagDTO.getName()).isPresent()) {
            throw new DuplicateResourceException("Tag with name '" + tagDTO.getName() + "' already exists");
        }

        tag.setName(tagDTO.getName