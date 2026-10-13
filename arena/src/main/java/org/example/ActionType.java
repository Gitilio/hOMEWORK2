package org.example;

public enum ActionType {
    BASE_ATTACK("базовая атака"),
    SPECIAL_SKILL("особое умение"),
    REST("пропуск хода");


    private final String moveType;

    ActionType(String moveType) {
        this.moveType = moveType;
    }

    public String getMoveType() {
        return moveType;
    }
}
