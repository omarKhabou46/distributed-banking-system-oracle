package com.enset.backend.controller;

import com.enset.backend.dto.AgenceDTO;
import com.enset.backend.services.AgenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/agence")
public class AgenceController {

    private final AgenceService agenceService;

    @GetMapping("/all")
    public ResponseEntity<List<AgenceDTO>> getAllAgences() {
        return ResponseEntity.ok(agenceService.findAllAgence());
    }
}
