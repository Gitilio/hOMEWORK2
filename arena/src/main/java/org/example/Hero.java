package org.example;

public abstract class Hero {
    public static final int MIN_STAT_VALUE = 1;

    private final String name;
    private final int maxHealth;
    private final int baseAttack;
    private int health;

    protected Hero(String name, int maxHealth, int baseAttack) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Необходимо назвать персонажа");
        }
        if (maxHealth < MIN_STAT_VALUE) {
            throw new IllegalArgumentException("Максимальное здоровье не может быть меньше минимального порога");
        }
        if (baseAttack < MIN_STAT_VALUE) {
            throw new IllegalArgumentException("Базовый урон не может быть меньше минимального порога");
        }
        this.name = name.trim();
        this.maxHealth = maxHealth;
        this.baseAttack = baseAttack;
        this.health = maxHealth;
    }

    public String getName() {
        return name;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public int getHealth() {
        return health;
    }

    public abstract void attack(Hero target);

    public abstract ActionType makeTurn(Hero target);

    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("урон не может быть отрицательным");
        }
        if (damage == 0 || health == 0) {
            return;
        }
        health -= damage;
        if (health <= 0) {
            health = 0;
            System.out.println(name + " пал в бою!");
        }
    }

    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("лечение не может быть отрицательным");
        }
        if (amount == 0 || health == 0) {
            return;
        }
        health = amount >= maxHealth - health ? maxHealth : health + amount;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getResources() {
        return "";
    }
}



