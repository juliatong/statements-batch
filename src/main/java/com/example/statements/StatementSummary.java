package com.example.statements;

import java.math.BigDecimal;

public record StatementSummary(String iban, String currency, BigDecimal closingBalance, int entries) {
}
