package org.example;

public class Mage extends Hero implements Castable, Restable {
    private final int maxMana;
    private int mana;

    public Mage(String name, int maxHealth, int baseAttack, int maxMana) {
        super(name, maxHealth, baseAttack);
        if (maxMana < MIN_STAT_VALUE) {
            throw new IllegalArgumentException("мана не может быть меньше минимального порога");

        }
        this.maxMana = maxMana;
        this.mana = maxMana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public void attack(Hero target) {
        if (target == null) {
            throw new IllegalArgumentException("Необходимо выбрать цель");
        }
        if (mana >= 10) {
            target.takeDamage(getBaseAttack() * 2);
            System.out.println(getName() + " наносит " + getBaseAttack() * 2 + " магического урона по " + target.getName());
            mana -= 10;
        } else {
            target.takeDamage(getBaseAttack() / 2);
            System.out.println(getName() + " наносит " + getBaseAttack() / 2 + " физического урона по " + target.getName());
            System.out.println(getName() + " восстанавливает " + Math.min(5, maxMana-mana) + " маны");
            mana = Math.min(mana + 5, maxMana);
        }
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
        return mana >= 25;
    }

    @Override
    public void castSpecialSkill(Hero target) {
        if (target == null) {
            throw new IllegalArgumentException("Необходимо выбрать цель");
        }
        if (!canCast()) {
            System.out.println("Маг попытался скастовать огненную глыбу, но потянул спину!");
            return;
        }

        int pureDamage = 3 * getBaseAttack();
        target.takeDamage(pureDamage);
        System.out.println(getName() + " наносит " + pureDamage + " магического урона по " + target.getName());
        mana -= 25;
    }

    @Override
    public boolean needsRest() {
        return (mana == 0) || (getHealth() * 100) < (getMaxHealth() * 30);
    }

    @Override
    public void rest() {
        int regeneratedHealth = getBaseAttack();
        System.out.println(getName() + " использует Исцеляющую медитацию и восстанавливает себе " + regeneratedHealth + " здоровья");
        heal(regeneratedHealth);
        mana = maxMana;
    }

    @Override
    public String getResources() {
        return "Мана " + mana + "/" + maxMana;
    }

}










