package org.example;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Список на основе динамического массива.
 * Элементы хранятся во внутреннем массиве {@code Object[]}
 * <p>
 * При заполнении список увеличивает емкость в 1,5 раза
 * <p>
 * Значения {@code null} не допускаются
 * @param <E> тип элементов списка
 */

public class CustomArrayList<E> implements CustomList<E> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] elements;
    private int size;

    /**
     * Создаёт пустой список с базовой емкостью 10.
     */
    public CustomArrayList() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Создаёт пустой список с заданной начальной емкостью.
     *
     * @param capacity начальная емкость, она должна быть положительной
     * @throws IllegalArgumentException если {@code capacity <= 0}
     */
    public CustomArrayList(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be positive: " + capacity);
        }
        this.elements = new Object[capacity];
    }

    /**
     * Добавляет элемент в конец списка.
     *
     * @param element добавляемый элемент, он не может быть {@code null}
     * @throws NullPointerException если {@code element == null}
     */
    @Override
    public void add(E element) {
        Objects.requireNonNull(element, "element must't be null");
        if (size == elements.length) {
            grow();
        }
        elements[size++] = element;
    }

    /**
     * Возвращает элемент по индексу.
     *
     * @param index индекс от 0 до {@code size - 1}
     * @return элемент в указанной позиции
     * @throws IndexOutOfBoundsException если индекс вне диапазона
     */
    @Override
    @SuppressWarnings("unchecked")
    public E get(int index) {
        checkIndex(index);
        return (E) elements[index];
    }

    /**
     * Удаляет элемент по индексу и сдвигает хвост списка влево.
     *
     * @param index индекс от 0 до {@code size - 1}
     * @return удалённый элемент
     * @throws IndexOutOfBoundsException если индекс вне диапазона
     */
    @Override
    @SuppressWarnings("unchecked")
    public E remove(int index) {
        checkIndex(index);
        E removed = (E) elements[index];
        int movedCount = size - index - 1;
        if (movedCount > 0) {
            System.arraycopy(elements, index + 1, elements, index, movedCount);
        }
        elements[--size] = null;
        return removed;
    }

    /**
     * Возвращает количество элементов в списке.
     *
     * @return размер списка
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Проверяет список на пустоту.
     *
     * @return {@code true} если в списке нет элементов
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Возвращает итератор по элементам от индекса 0 до {@code size - 1}.
     * <p>
     * Метод {@code remove()} итератора не поддерживается
     * @return итератор по элементам списка
     */
    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            private int cursor;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @Override
            @SuppressWarnings("unchecked")
            public E next() {
                if (cursor >= size) {
                    throw new NoSuchElementException();
                }
                return (E) elements[cursor++];
            }
        };
    }

    private void grow() {
        int oldCapacity = elements.length;
        int newCapacity = Math.max(oldCapacity + (oldCapacity >> 1), oldCapacity + 1);
        elements = Arrays.copyOf(elements, newCapacity);
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
    }
}