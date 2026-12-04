package com.enset.backend.services;

import com.enset.backend.dao.AgenceRepository;
import com.enset.backend.dto.AgenceDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceService {

    private final AgenceRepository agenceRepository;

    public List<AgenceDTO> findAllAgence() {
        return agenceRepository.findAll();
    }

}
