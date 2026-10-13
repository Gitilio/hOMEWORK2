package org.example;

public class Arena {

    private final Hero fighter1;
    private final Hero fighter2;
    private int roundCounter;

    public Arena(Hero fighter1, Hero fighter2) {
        if (fighter1 == null || fighter2 == null || fighter2 == fighter1) {
            throw new IllegalArgumentException("Нужно создать двоих героев");
        }

        this.fighter1 = fighter1;
        this.fighter2 = fighter2;
        this.roundCounter = 0;
    }

    public void startTournament() {
        System.out.println("=========== Бой начинается ===========");
        while (fighter1.isAlive() && fighter2.isAlive()) {
            roundCounter++;
            System.out.println("=========== Раунд №" + roundCounter + " ===========");

            Hero attacker = fighter1;
            Hero defender = fighter2;

            if (Math.random() < 0.5) {
                attacker = fighter2;
                defender = fighter1;
            }

            ActionType action = attacker.makeTurn(defender);
            System.out.println("Игрок " + attacker.getName() + " совершил действие: " + action.getMoveType());

            if (!defender.isAlive()) {
                printStatus(fighter1);
                printStatus(fighter2);
                break;
            }

            action = defender.makeTurn(attacker);
            System.out.println("Игрок " + defender.getName() + " совершил действие: " + action.getMoveType());

            if (!attacker.isAlive()) {
                printStatus(fighter1);
                printStatus(fighter2);
                break;
            }

            printStatus(fighter1);
            printStatus(fighter2);
        }

        if (fighter1.isAlive() && !fighter2.isAlive()) {
            System.out.println("Победил " + fighter1.getName());
        } else {
            System.out.println("Победил " + fighter2.getName());
        }
    }

    private void printStatus(Hero fighter) {
        String resources = fighter.getResources();
        String status = "Здоровье " + fighter.getName() + " " + fighter.getHealth() + "/" + fighter.getMaxHealth();

        if (resources != null && !resources.isEmpty()) {
            status = status + ", " + resources;
        }
        System.out.println(status);
    }

}
