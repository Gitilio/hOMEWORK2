package org.example;

import java.util.*;

/**
 * Создание реестров студентов и выборки из них
 */
public class StudentRegister {
    private StudentRegister() {
    }

    /**
     * Создаёт пустой {@link HashMap}, ключ - id
     *
     * @return новый пустой {@code HashMap}
     */
    public static Map<Integer, Student> createHashRegistry() {
        return new HashMap<>();
    }

    /**
     * Создаёт пустой {@link TreeMap}, ключи отсортированы по убыванию
     *
     * @return новый пустой {@code TreeMap}, ключи отсортированы по убыванию
     */
    public static NavigableMap<Integer, Student> createDescendingRegistry() {
        return new TreeMap<>(Collections.reverseOrder());
    }

    /**
     * Возвращает студентов с оценкой в диапазоне {@code [minGrade, maxGrade]} включительно
     * Переданная карта не изменяется
     *
     * @param students карта студентов
     * @param minGrade нижняя граница
     * @param maxGrade верхняя граница
     * @return новый изменяемый список подходящих студентов
     * @throws IllegalArgumentException если {@code minGrade > maxGrade}
     * @throws IllegalArgumentException если границы выходят за пределы от 0.0 до 10.0
     */
    public static List<Student> findStudentsByGradeRange(
            Map<Integer, Student> students,
            double minGrade,
            double maxGrade) {
        if (!(minGrade >= Student.MIN_GRADE && maxGrade <= Student.MAX_GRADE && minGrade <= maxGrade)) {
            throw new IllegalArgumentException("Invalid grade range: [" + minGrade + ", " + maxGrade + "]");
        }
        List<Student> result = new ArrayList<>();
        for (Student student : students.values()) {
            if (student.grade() >= minGrade && student.grade() <= maxGrade) {
                result.add(student);
            }
        }
        return result;
    }

    /**
     * Возвращает не более {@code n} студентов с наибольшими id в порядке убывания id
     * Переданная карта не изменяется
     *
     * @param students карта, созданная с сортировкой ключей по убыванию
     * @param n максимальное количество студентов
     * @return новый изменяемый список
     * @throws IllegalArgumentException если {@code n < 0} или ключи карты отсортированы не по убыванию
     */
    public static List<Student> getTopNStudentsById(NavigableMap<Integer, Student> students, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must not be negative: " + n);
        }

        // Улучшенная проверка на убывание ключей
        if (students.size() > 1) {
            // Если первый ключ меньше последнего, значит сортировка по возрастанию
            if (students.firstKey() < students.lastKey()) {
                throw new IllegalArgumentException("Map must be sorted by keys in descending order");
            }
        } else {
            // Для пустых карт или карт с 1 элементом проверяем компаратор
            Comparator<? super Integer> comparator = students.comparator();
            if (comparator == null || comparator.compare(1, 2) <= 0) {
                throw new IllegalArgumentException("Map must be sorted by keys in descending order");
            }
        }

        List<Student> result = new ArrayList<>();
        for (Student student : students.values()) {
            if (result.size() >= n) {
                break;
            }
            result.add(student);
        }
        return result;
    }
}