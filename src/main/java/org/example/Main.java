package org.example;
import java.math.BigDecimal;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static BigDecimal getAmount(Scanner input) {
        if (!input.hasNext()) {
            return null;
        }

        String amount = input.next().replace(',', '.');
        if (!amount.matches("[+-]?\\d+(\\.\\d+)?")) {
            return null;
        }

        return new BigDecimal(amount);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Account acc = new Account(99999, 999, new BigDecimal("10.00"), BankType.AUM);

        System.out.println("Введите номер карты");

        if (!input.hasNextInt()) {
            System.out.println("Нужно ввести число");
            return;
        }

        int cardNum = input.nextInt();

        System.out.println("Введите пин-код");

        if (!input.hasNextInt()) {
            System.out.println("Нужно ввести число");
            return;
        }

        int pin = input.nextInt();

        if (cardNum != acc.getCardNum() || pin != acc.getPin()) {
            System.out.println("Неверный номер кары или пин-код");
            return;
        }

        System.out.println("Добро пожаловать");
        System.out.println(acc);

        CashMachine ATM = new CashMachine();

        System.out.println("1 - пополнить баланс");
        System.out.println("2 - вывести с баланса");

        if (!input.hasNextInt()) {
            System.out.println("Нужно ввести число");
            return;
        }

        int choice = input.nextInt();

        if (choice == 1) {
            System.out.println("Введите сумму пополнения");
            BigDecimal depositAmount = getAmount(input);
            acc.balance = ATM.deposit(acc.getBalance(), depositAmount);
            System.out.println("Баланс: " + acc.getBalance().toPlainString() + " руб.");
        } else if (choice == 2) {
            System.out.println("Введите сумму вывода");
            BigDecimal withdrawAmount = getAmount(input);
            acc.balance = ATM.withdraw(acc.getBalance(), withdrawAmount, acc.getBankType());
            System.out.println("Баланс: " + acc.getBalance().toPlainString() + " руб.");

        } else {
            System.out.println("Нужно ввести или 1, или 2");
        }
    }
}