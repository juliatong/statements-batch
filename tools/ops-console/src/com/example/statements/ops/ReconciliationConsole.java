package com.example.statements.ops;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReconciliationConsole {

    private final DataSource dataSource;

    public ReconciliationConsole(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/ops/reconcile")
    public List<String> unmatched(@RequestParam("batchId") String batchId) throws Exception {
        List<String> refs = new ArrayList<>();
        try (Connection c = dataSource.getConnection(); Statement st = c.createStatement()) {
            ResultSet rs = st.executeQuery(
                    "SELECT entry_ref FROM statement_entries WHERE matched = false AND batch_id = '" + batchId + "'");
            while (rs.next()) {
                refs.add(rs.getString(1));
            }
        }
        return refs;
    }
}
