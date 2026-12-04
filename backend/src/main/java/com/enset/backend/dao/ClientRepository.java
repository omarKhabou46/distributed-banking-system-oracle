package com.enset.backend.dao;

import com.enset.backend.dto.ClientDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ClientRepository {

    private final JdbcTemplate jdbcTemplate;


    public List<ClientDTO> findAllCLients() {
        String sql = """
                SELECT id_client, nom, prenom, email,
                id_agence, site_source
                FROM V_CLIENTS_DISTRIBUES
                ORDER BY site_source, id_client                                             
                """;
        return
                jdbcTemplate.query(sql, (rs, rowNum) ->
                        new ClientDTO(
                                rs.getLong("id_client"),
                                rs.getString("nom"),
                                rs.getString("prenom"),
                                rs.getString("email"),
                                rs.getLong("id_agence"),
                                rs.getString("site_source")
                        )
                );
    }

}
