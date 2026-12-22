package com.example.statements;

import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatementImportController {

    private final StatementParser parser;
    private final StatementNotice notice;

    public StatementImportController(StatementParser parser, StatementNotice notice) {
        this.parser = parser;
        this.notice = notice;
    }

    // Correspondent banks upload their end-of-day statement here.
    @PostMapping(path = "/imports", consumes = {"application/xml", "text/xml"})
    public Map<String, Object> importStatement(HttpServletRequest request) throws Exception {
        StatementSummary summary = parser.parse(request.getInputStream());
        return Map.of(
                "iban", summary.iban(),
                "closingBalance", summary.closingBalance(),
                "entries", summary.entries(),
                "notice", notice.render(summary));
    }
}
