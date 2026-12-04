package com.enset.backend.controller;

import com.enset.backend.dto.ClientDTO;
import com.enset.backend.dto.CompteDTO;
import com.enset.backend.services.ClientService;
import com.enset.backend.services.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/account")
public class CompteController {

    private final CompteService compteService;

    @GetMapping("/all")
    public ResponseEntity<List<CompteDTO>> getAllAccounts() {
        return ResponseEntity.ok(compteService.getAllAccounts());
    }


}
