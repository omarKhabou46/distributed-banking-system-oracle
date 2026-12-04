package com.enset.backend.services;

import com.enset.backend.dao.CompteRepository;
import com.enset.backend.dto.CompteDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompteService {

    private final CompteRepository compteRepository;

    public List<CompteDTO> getAllAccounts() {
        return compteRepository.findAllAccounts();
    }

}
