package com.enset.backend.dao;

import com.enset.backend.dto.VirementDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class OperationRepository {
    private final JdbcTemplate jdbcTemplate;


    public void virement(VirementDTO virementDTO) {

        jdbcTemplate.execute(
                "{call EFFECTUER_VIREMENT(?, ?, ?)}",
                (CallableStatementCallback<Void>) cs -> {

                    cs.setString(1, virementDTO.compteSource());
                    cs.setString(2, virementDTO.compteDestination());
                    cs.setBigDecimal(3, virementDTO.montant());

                    cs.execute();

                    return null;
                }
        );

    }

}
