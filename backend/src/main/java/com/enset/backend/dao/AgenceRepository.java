package com.enset.backend.dao;

import com.enset.backend.dto.AgenceDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class AgenceRepository {
    private final JdbcTemplate jdbcTemplate;

    public List<AgenceDTO> findAll() {

        // V_agences_distribuees que nous avons deja cree
        String sql = """
            SELECT id_agence, nom, ville, site_source
            FROM V_AGENCES_DISTRIBUEES
            ORDER BY site_source, id_agence
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new AgenceDTO(
                        rs.getLong("id_agence"),
                        rs.getString("nom"),
                        rs.getString("ville"),
                        rs.getString("site_source")
                )
        );
    }
}
