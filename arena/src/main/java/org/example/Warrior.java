package org.example;

public class Warrior extends Hero implements Castable, Restable {
    private final int armor;

    public Warrior(String name, int maxHealth, int baseAttack, int armor) {
        super(name, maxHealth, baseAttack);
        if (armor < MIN_STAT_VALUE) {
            throw new IllegalArgumentException("броня не может быть меньше минимального порога");

        }
        this.armor = armor;
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public void takeDamage(int damage) {
        if (damage <= 0) {
            return;
        }
        super.takeDamage(Math.max(1, damage - armor));
    }

    @Override
    public void attack(Hero target) {
        if (target == null) {
            throw new IllegalArgumentException("Необходимо выбрать цель");
        }
        target.takeDamage(getBaseAttack());
        System.out.println(getName() + " наносит " + getBaseAttack() + " физического урона по " + target.getName());
    }

    @Override
    public ActionType makeTurn(Hero target) {
        if (canCast()) {
            castSpecialSkill(target);
            return ActionType.SPECIAL_SKILL;
        }
        if (needsRest()) {
            rest();
            return ActionType.REST;
        }
        attack(target);
        return ActionType.BASE_ATTACK;
    }

    @Override
    public boolean canCast() {
        return (getHealth() * 2) < getMaxHealth();
    }

    @Override
    public void castSpecialSkill(Hero target) {
        if (target == null) {
            throw new IllegalArgumentException("Необходимо выбрать цель");
        }
        if (!canCast()) {
            System.out.println("Воин попытался ударить щитом, но потерял равновесие!");
            return;
        }

        int pureDamage = armor * 2 + getBaseAttack();
        target.takeDamage(pureDamage);
        System.out.println(getName() + " наносит " + pureDamage + " чистого урона по " + target.getName());
    }

    @Override
    public boolean needsRest() {
        return (getHealth() * 100) < (getMaxHealth() * 15);
    }

    @Override
    public void rest() {
        int regeneratedHealth = armor * 2;
        System.out.println(getName() + " использует Второе дыхание и восстанавливает себе " + regeneratedHealth + " здоровья");
        heal(regeneratedHealth);
    }

}










