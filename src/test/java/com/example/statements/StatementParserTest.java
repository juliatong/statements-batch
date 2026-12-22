package com.example.statements;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.InputStream;
import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class StatementParserTest {

    @Test
    void readsClosingBalanceAndEntries() throws Exception {
        try (InputStream in = getClass().getResourceAsStream("/camt053-sample.xml")) {
            StatementSummary s = new StatementParser().parse(in);
            assertThat(s.iban()).isEqualTo("GB33BUKB20201555555555");
            assertThat(s.currency()).isEqualTo("SGD");
            assertThat(s.closingBalance()).isEqualByComparingTo(new BigDecimal("131250.75"));
            assertThat(s.entries()).isEqualTo(2);
        }
    }

    @Test
    void noticeNamesTheAccountAndBalance() {
        String line = new StatementNotice().render(
                new StatementSummary("GB33BUKB20201555555555", "SGD", new BigDecimal("131250.75"), 2));
        assertThat(line).isEqualTo(
                "Statement imported for GB33BUKB20201555555555: closing balance SGD 131250.75, 2 entries");
    }
}
