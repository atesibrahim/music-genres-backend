package com.example.app.service;

import com.example.app.exception.DuplicateResourceException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.Instrument;
import com.example.app.repository.InstrumentRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class InstrumentService {
    
    private final InstrumentRepository instrumentRepository;

    public InstrumentService(InstrumentRepository instrumentRepository) {
        this.instrumentRepository = instrumentRepository;
    }

    public Instrument createInstrument(Instrument instrument) {
        if (instrumentRepository.findByName(instrument.getName()).isPresent()) {
            throw new DuplicateResourceException("Instrument with name '" + instrument.getName() + "' already exists");
        }
        return instrumentRepository.save(instrument);
    }

    public Instrument getInstrumentById(UUID id) {
        return instrumentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instrument not found with id: " + id));
    }

    public List<Instrument> getAllInstruments() {
        return instrumentRepository.findAll();
    }

    public Instrument updateInstrument(UUID id, Instrument instrumentDetails) {
        Instrument instrument = getInstrumentById(id);
        
        if (instrumentDetails.getName() != null && !instrumentDetails.getName().equals(instrument.getName())) {
            if (instrumentRepository.findByName(instrumentDetails.getName()).isPresent()) {
                throw new DuplicateResourceException("Instrument with name '" + instrumentDetails.getName() + "' already exists");
            }
            instrument.setName(instrumentDetails.getName());
        }
        
        if (instrumentDetails.getCategory() != null) {
            instrument.setCategory(instrumentDetails.getCategory());
        }
        if (instrumentDetails.getDescription() != null) {
            instrument.setDescription(instrumentDetails.getDescription());
        }
        
        return instrumentRepository.save(instrument);
    }

    public void deleteInstrument(UUID id) {
        Instrument instrument = getInstrumentById(id);
        instrumentRepository.delete(instrument);
    }
}