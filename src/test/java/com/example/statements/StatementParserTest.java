package com.example.statements;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import org.xml.sax.SAXParseException;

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
    void rejectsDoctypeDeclarations() {
        String xml = """
                <!DOCTYPE Document>
                <Document xmlns="urn:iso:std:iso:20022:tech:xsd:camt.053.001.08"/>
                """;
        InputStream in = new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8));

        assertThatThrownBy(() -> new StatementParser().parse(in))
                .isInstanceOf(SAXParseException.class);
    }

    @Test
    void noticeNamesTheAccountAndBalance() {
        String line = new StatementNotice().render(
                new StatementSummary("GB33BUKB20201555555555", "SGD", new BigDecimal("131250.75"), 2));
        assertThat(line).isEqualTo(
                "Statement imported for GB33BUKB20201555555555: closing balance SGD 131250.75, 2 entries");
    }
}
