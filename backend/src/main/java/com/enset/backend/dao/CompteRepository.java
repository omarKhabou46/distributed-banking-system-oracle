package com.enset.backend.dao;

import com.enset.backend.dto.CompteDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CompteRepository {

    private final JdbcTemplate jdbcTemplate;


    public List<CompteDTO> findAllAccounts() {
        String sql = """
                SELECT *
                FROM V_COMPTES_DISTRIBUES
                ORDER BY site_source, id_compte                                             
                """;
        return
                jdbcTemplate.query(sql, (rs, rowNum) ->
                        new CompteDTO(
                                rs.getLong("id_compte"),
                                rs.getString("numero_compte"),
                                rs.getBigDecimal("solde"),
                                rs.getString("devise"),
                                rs.getLong("id_client"),
                                rs.getString("site_source")
                        )
                );
    }

}
