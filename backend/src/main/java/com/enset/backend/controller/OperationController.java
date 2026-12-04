package com.enset.backend.controller;

import com.enset.backend.dto.VirementDTO;
import com.enset.backend.services.OperationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/operations")
public class OperationController {

    private final OperationService operationService;

    @PostMapping("/virement")
    public ResponseEntity<String> effectuerVirement(VirementDTO virementDTO) {
        operationService.effectuerVirement(virementDTO);
        return ResponseEntity.ok("Virement effectué avec succès.");
    }

}
