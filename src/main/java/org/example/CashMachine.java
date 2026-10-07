package org.example;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class CashMachine implements WithdrawalOperations, DepositOperations {

    @Override
    public BigDecimal deposit (BigDecimal balance, BigDecimal amount){
        if(amount == null || amount.compareTo(BigDecimal.ZERO)<=0)
        {
            System.out.println("Неверная сумма ввода");
            return balance;
        }
        return balance.add(amount).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal withdraw(BigDecimal balance, BigDecimal amount, BankType bankType) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Неверная сумма вывода");
            return balance;
        }

        BigDecimal comission = applyComission(amount, bankType);
        BigDecimal resultBalance = amount.add(comission);

        if(resultBalance.compareTo(balance)>0){
            System.out.println("Недостаточно средств на счете");
            return balance;
        }

        return balance.subtract(resultBalance).setScale(2, RoundingMode.HALF_UP);
    }
}

