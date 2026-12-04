package com.enset.backend.services;

import com.enset.backend.dao.OperationRepository;
import com.enset.backend.dto.VirementDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OperationService {

    private final OperationRepository operationRepository;

    public void effectuerVirement(VirementDTO virementDTO) {
        operationRepository.virement(virementDTO);
    }

}
