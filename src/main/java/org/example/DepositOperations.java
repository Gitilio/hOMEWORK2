package org.example;
import java.math.BigDecimal;
import java.math.RoundingMode;

public interface DepositOperations {
    BigDecimal deposit(BigDecimal balance, BigDecimal amount);
}
