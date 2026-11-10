package org.example;

/**
 * Модель студента.
 *
 * @param id    положительный уникальный идентификатор
 * @param name  непустое имя;
 * @param grade оценка в диапазоне от 0.0 до 10.0 включительно
 */
public record Student(int id, String name, double grade) {


    public static final double MIN_GRADE = 0.0;
    public static final double MAX_GRADE = 10.0;

    /**
     * Проверяет корректность данных студента.
     *
     * @throws IllegalArgumentException если {@code id <= 0}, или имя пустое, или {@code null}
     * @throws IllegalArgumentException если оценка вне диапазона от 0.0 до 10.0
     */
    public Student {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be positive: " + id);
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (!(grade >= MIN_GRADE && grade <= MAX_GRADE)) {
            throw new IllegalArgumentException("grade must be in [0.0, 10.0]: " + grade);
        }
    }
}