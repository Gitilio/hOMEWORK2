package org.example;
import java.util.Scanner;

public class Main {

    private static Hero createHero(Scanner scan) {
        while (true) {
            int type = readNumber(scan, "Выберите тип персонажа: 1 - воин, 2 - маг");
            if (type != 1 && type != 2) {
                System.out.println("Нужно выбрать или 1, или 2");
                continue;
            }

            String name = readUnemptyLine(scan);
            int maxHealth = readComparedNumber(scan, "Введите максимальное здоровье", Hero.MIN_STAT_VALUE);
            int baseAttack = readComparedNumber(scan, "Введите базовую атаку", Hero.MIN_STAT_VALUE);

            if (type == 1) {
                int armor = readComparedNumber(scan, "Введите броню", Hero.MIN_STAT_VALUE);
                return new Warrior(name, maxHealth, baseAttack, armor);
            }

            int maxMana = readComparedNumber(scan, "Введите максимальную ману", Hero.MIN_STAT_VALUE);
            return new Mage(name, maxHealth, baseAttack, maxMana);
        }
    }

    private static int readNumber(Scanner scan, String message) {
        while (true) {
            System.out.println(message);

            if (scan.hasNextInt()) {
                int value = scan.nextInt();
                scan.nextLine();
                return value;
            }

            System.out.println("Нужно ввести целое число");
            scan.nextLine();
        }
    }

    private static int readComparedNumber(Scanner scan, String message, int min) {
        while (true) {
            int value = readNumber(scan, message);
            if (value >= min) {
                return value;
            }
            System.out.println("Значение не может быть меньше, чем " + min);
        }

    }

    private static String readUnemptyLine(Scanner scan) {
        while (true) {
            System.out.println("Введите имя");
            String value = scan.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Ошибка: строка не может быть пустой.");
        }
    }

    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            Hero hero1 = createHero(scan);
            Hero hero2 = createHero(scan);
            System.out.println();
            new Arena(hero1, hero2).startTournament();
        }
    }
}