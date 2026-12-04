package com.enset.backend.dto;

public record AgenceDTO(
        Long idAgence,
        String nom,
        String ville,
        String siteSource
) {
}
