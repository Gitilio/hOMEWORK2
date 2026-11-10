package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class CustomArrayListTests {

    private CustomList<String> list;

    @BeforeEach
    void setUp() {
        list = new CustomArrayList<>();
    }

    private void addAll(String... values) {
        for (String value : values) {
            list.add(value);
        }
    }

    private String joined() {
        StringBuilder sb = new StringBuilder();
        for (String s : list) {
            sb.append(s);
        }
        return sb.toString();
    }

    @Test
    void shouldBeEmptyWhenCreated() {
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void shouldKeepInsertionOrderWhenAdding() {
        list.add("a");
        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
        addAll("b", "c");
        assertEquals(3, list.size());
        assertEquals("abc", joined());
    }

    @Test
    void shouldExpandCapacityAndKeepDataWhenAddingMoreThanTenElements() {
        CustomList<Integer> numbers = new CustomArrayList<>();
        for (int i = 0; i < 50; i++) {
            numbers.add(i);
        }
        assertEquals(50, numbers.size());
        for (int i = 0; i < 50; i++) {
            assertEquals(i, numbers.get(i));
        }
    }

    @Test
    void shouldReturnFirstMiddleAndLastElements() {
        addAll("a", "b", "c", "d", "e");
        assertEquals("a", list.get(0));
        assertEquals("c", list.get(2));
        assertEquals("e", list.get(4));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 3})
    void shouldThrowExceptionWhenGettingByInvalidIndex(int index) {
        addAll("a", "b", "c");
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(index));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 3})
    void shouldThrowExceptionWhenRemovingByInvalidIndex(int index) {
        addAll("a", "b", "c");
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(index));
        assertEquals(3, list.size());
    }

    @ParameterizedTest
    @CsvSource({"0,a,bcde", "2,c,abde", "4,e,abcd"})
    void shouldReturnRemovedElementAndShiftTailWhenRemoving(int index, String expected, String remaining) {
        addAll("a", "b", "c", "d", "e");
        assertEquals(expected, list.remove(index));
        assertEquals(4, list.size());
        assertEquals(remaining, joined());
    }

    @Test
    void shouldThrowNullPointerExceptionWhenAddingNull() {
        assertThrows(NullPointerException.class, () -> list.add(null));
        assertEquals(0, list.size());
    }

    @Test
    void shouldTraverseElementsInOrderWhenUsingIterator() {
        addAll("a", "b", "c");
        Iterator<String> it = list.iterator();
        assertEquals("a", it.next());
        assertEquals("b", it.next());
        assertEquals("c", it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void shouldThrowNoSuchElementExceptionWhenIteratorIsExhausted() {
        addAll("a");
        Iterator<String> it = list.iterator();
        it.next();
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    void shouldThrowNoSuchElementExceptionWhenIteratorIsEmpty() {
        Iterator<String> it = list.iterator();
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenCapacityIsZero() {
        assertThrows(IllegalArgumentException.class, () -> new CustomArrayList<String>(0));
    }
}