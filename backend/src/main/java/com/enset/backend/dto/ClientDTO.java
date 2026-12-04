package com.enset.backend.dto;

public record ClientDTO(long id, String nom, String prenom, String email, long agence_id, String siteSource) {
}
