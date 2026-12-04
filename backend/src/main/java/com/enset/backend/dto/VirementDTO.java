package com.enset.backend.dto;

import java.math.BigDecimal;

public record VirementDTO(String compteSource, String compteDestination, BigDecimal montant) {
}
