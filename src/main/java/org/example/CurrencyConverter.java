package org.example;

import lombok.Data;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Data

public class CurrencyConverter {
    private static final BigDecimal CHANGE_RATE = new BigDecimal("0.85");
    private BigDecimal dollars;

    public CurrencyConverter(BigDecimal dollars) {
        this.dollars = dollars;
    }
    public static BigDecimal convertToEuros(BigDecimal dollars) {
        if (dollars.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Сумма должна быть > 0");
        }
        return dollars
                .multiply(CHANGE_RATE)
                .setScale(2, RoundingMode.HALF_UP);

    }
}
