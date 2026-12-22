package com.example.statements;

import java.util.Map;

import org.apache.commons.text.StringSubstitutor;
import org.springframework.stereotype.Component;

/** Builds the one-line notice that operations sees for each imported statement. */
@Component
public class StatementNotice {

    private static final String TEMPLATE =
            "Statement imported for ${iban}: closing balance ${currency} ${balance}, ${entries} entries";

    public String render(StatementSummary s) {
        return new StringSubstitutor(Map.of(
                "iban", s.iban(),
                "currency", s.currency(),
                "balance", s.closingBalance().toPlainString(),
                "entries", String.valueOf(s.entries()))).replace(TEMPLATE);
    }
}
