package org.example;
import java.math.BigDecimal;
import java.math.RoundingMode;

public interface WithdrawalOperations {

    BigDecimal withdraw(BigDecimal balance, BigDecimal amount, BankType bankType);

    default BigDecimal applyComission(BigDecimal amount, BankType bankType) {

        if (amount == null || bankType == null) {
            return new BigDecimal("0.00");
        }

        BigDecimal comission = amount.multiply((bankType.getComission()));
        comission = comission.setScale(2, RoundingMode.HALF_UP);
        return comission;
    }
}
