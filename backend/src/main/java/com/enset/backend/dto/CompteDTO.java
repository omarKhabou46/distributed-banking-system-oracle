package com.enset.backend.dto;

import java.math.BigDecimal;

public record CompteDTO(Long id, String numCompte, BigDecimal solde, String devise, Long idClient, String siteSource) {
}
