package org.example;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Account {
    public int cardNum;
    public int pin;
    public BigDecimal balance;
    public BankType bankType;

    public Account(int cardNum, int pin, BigDecimal balance, BankType bankType) {
        if (9999 < cardNum && cardNum <= 99999) {
            this.cardNum = cardNum;
        } else {
            this.cardNum = 0;
        }

        if (99 < pin && pin <= 999) {
            this.pin = pin;
        } else {
            this.pin = 0;
        }

        BigDecimal nulik = new BigDecimal("0.00");
        if (balance == null || balance.compareTo(nulik) <= 0) {
            this.balance = new BigDecimal("0.00");
        } else {
            this.balance = balance.setScale(2, RoundingMode.HALF_UP);
        }

        this.bankType = Objects.requireNonNullElse(bankType, BankType.NEO);
    }

    public int getCardNum() {
        return cardNum;
    }

    public int getPin() {
        return pin;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public BankType getBankType() {
        return bankType;
    }

    @Override
    public String toString(){
        return bankType.getName() + " Карта: " + cardNum + ", Баланс: " + balance.toPlainString() + " руб.";
    }

}
