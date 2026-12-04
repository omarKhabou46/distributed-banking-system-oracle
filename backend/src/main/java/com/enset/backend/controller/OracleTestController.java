package com.enset.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class OracleTestController {

    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/api/test/oracle")
    public Map<String, Object> testOracle() {

        return jdbcTemplate.queryForMap("""
            SELECT
                USER AS username,
                SYS_CONTEXT('USERENV', 'CON_NAME') AS pdb,
                SYSDATE AS database_date
            FROM DUAL
            """);
    }



}
