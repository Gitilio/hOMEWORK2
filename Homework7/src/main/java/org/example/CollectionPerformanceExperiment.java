package org.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.ToLongFunction;

/**
 * Эксперимент, сравнивающий {@link ArrayList} и {@link LinkedList} на шести сценариях
 * Перед замером выполняются прогревочные запуски
 * Каждый сценарий измеряется несколько раз
 * В таблицу попадает среднее арифметическое
 * Прогревочные запуски не участвуют в подсчете итоговых результатов
 */
public final class CollectionPerformanceExperiment {

    private static final int ELEMENTS = 10000;
    private static final int WARMUP_RUNS = 5;
    private static final int MEASURED_RUNS = 10;

    private static long checksum;

    private record Scenario(String name, boolean prefilled, ToLongFunction<List<Integer>> operation) {
    }

    private CollectionPerformanceExperiment() {
    }

    /**
     * Запускает эксперимент и печатает таблицу результатов
     *
     * @param args не используются
     */
    public static void main(String[] args) {
        List<Scenario> scenarios = List.of(
                new Scenario("Добавление в конец", false, CollectionPerformanceExperiment::appendToEnd),
                new Scenario("Добавление в начало", false, CollectionPerformanceExperiment::insertAtStart),
                new Scenario("Добавление в середину", false, CollectionPerformanceExperiment::insertInMiddle),
                new Scenario("Доступ по индексу", true, CollectionPerformanceExperiment::readByIndex),
                new Scenario("Удаление из начала", true, CollectionPerformanceExperiment::removeFromStart),
                new Scenario("Удаление из конца", true, CollectionPerformanceExperiment::removeFromEnd));

        System.out.printf("%-22s | %8s | %14s | %14s%n", "Операция", "Элементов", "ArrayList, мс", "LinkedList, мс");
        System.out.println("-".repeat(67));

        for (Scenario scenario : scenarios) {
            long arrayListNanos = measure(ArrayList::new, scenario);
            long linkedListNanos = measure(LinkedList::new, scenario);
            System.out.printf("%-22s | %8d | %14.3f | %14.3f%n",
                    scenario.name(), ELEMENTS, arrayListNanos / 1_000_000.0, linkedListNanos / 1_000_000.0);
        }

        System.out.println("Контрольная сумма: " + checksum);
        System.out.println();
        System.out.println("Выводы:");
        printConclusion();
    }

    private static void printConclusion() {
        System.out.println("Добавление в конец у обеих коллекций амортизированно стоит O(1). ArrayList копирует массив при росте, а LinkedList выделяет память под каждый узел");
        System.out.println("____________________________________________________________________________________________");
        System.out.println("Добавление в начало у ArrayList медленнее, тк требует сдвига всех элементов за O(n)");
        System.out.println("LinkedList же переставляет ссылки за O(1)");
        System.out.println("____________________________________________________________________________________________");
        System.out.println("Вставка в середину у обеих коллекций O(n). ArrayList сдвигает половину массива, а LinkedList тратит время на поиск позиции, тк обходит узлы с начала");
        System.out.println("Обход узлов медленнее сдвига, поэтому здесь ArrayList выигрывает");
        System.out.println("____________________________________________________________________________________________");
        System.out.println("Доступ по индексу в ArrayList выполняется за O(1)");
        System.out.println("В LinkedList он требует O(n) на проход по ссылкам, поэтому цикл по индексам превращается в O(n^2)");
        System.out.println("____________________________________________________________________________________________");
        System.out.println("Удаление из начала у ArrayList требует сдвига элементов за O(n), а LinkedList удаляет первый узел за O(1)");
        System.out.println("____________________________________________________________________________________________");
        System.out.println("Удаление из конца дёшево в обоих случаях. ArrayList ничего не сдвигает, а LinkedList хранит ссылку на последний узел");
        System.out.println("____________________________________________________________________________________________");
        System.out.println("Массив лежит в памяти непрерывно, поэтому процессор эффективно использует кэш. Узлы LinkedList разбросаны по куче, что даёт промахи кэша и нагрузку на сборщик мусора");
        System.out.println("____________________________________________________________________________________________");
        System.out.println("ArrayList лучше при частом чтении и операциях в конце, LinkedList лучше при частых изменениях в начале списка");
        System.out.println("Абсолютные значения зависят от JVM и компьютера, также важны порядки величин");
    }
    private static long measure(Supplier<List<Integer>> factory, Scenario scenario) {
        for (int i = 0; i < WARMUP_RUNS; i++) {
            runOnce(factory, scenario);
        }
        long total = 0;
        for (int i = 0; i < MEASURED_RUNS; i++) {
            total += runOnce(factory, scenario);
        }
        return total / MEASURED_RUNS;
    }

    private static long runOnce(Supplier<List<Integer>> factory, Scenario scenario) {
        List<Integer> list = factory.get();
        if (scenario.prefilled()) {
            for (int i = 0; i < ELEMENTS; i++) {
                list.add(i);
            }
        }
        long start = System.nanoTime();
        long result = scenario.operation().applyAsLong(list);
        long elapsed = System.nanoTime() - start;
        checksum += result;
        return elapsed;
    }

    private static long appendToEnd(List<Integer> list) {
        for (int i = 0; i < ELEMENTS; i++) {
            list.add(i);
        }
        return list.size();
    }

    private static long insertAtStart(List<Integer> list) {
        for (int i = 0; i < ELEMENTS; i++) {
            list.add(0, i);
        }
        return list.size();
    }

    private static long insertInMiddle(List<Integer> list) {
        for (int i = 0; i < ELEMENTS; i++) {
            list.add(list.size() / 2, i);
        }
        return list.size();
    }

    private static long readByIndex(List<Integer> list) {
        long sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        return sum;
    }

    private static long removeFromStart(List<Integer> list) {
        long sum = 0;
        while (!list.isEmpty()) {
            sum += list.remove(0);
        }
        return sum;
    }

    private static long removeFromEnd(List<Integer> list) {
        long sum = 0;
        while (!list.isEmpty()) {
            sum += list.remove(list.size() - 1);
        }
        return sum;
    }
}