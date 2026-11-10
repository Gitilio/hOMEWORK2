package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class StudentTests {

    @Test
    void validStudentIsCreated() {
        Student s = new Student(1, "Vitya", 3.5);
        assertEquals(1, s.id());
        assertEquals("Vitya", s.name());
        assertEquals(3.5, s.grade());
    }

    @Test
    void boundaryGradesAreAllowed() {
        assertEquals(0.0, new Student(1, "A", 0.0).grade());
        assertEquals(10.0, new Student(2, "B", 10.0).grade());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -5})
    void nonPositiveIdIsRejected(int id) {
        assertThrows(IllegalArgumentException.class, () -> new Student(id, "Vitaliy", 9));
    }

    @Test
    void blankOrNullNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Student(1, " ", 8));
        assertThrows(IllegalArgumentException.class, () -> new Student(1, null, 3));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.1, 10.1, Double.NaN})
    void gradeOutOfRangeIsRejected(double grade) {
        assertThrows(IllegalArgumentException.class, () -> new Student(1, "Vitaliy", grade));
    }

    @Test
    void equalsAndHashCodeAreConsistent() {
        Student a = new Student(1, "Vitaliy", 5.4);
        Student b = new Student(1, "Vitaliy", 5.4);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, new Student(2, "Vitaliy", 5.4));
    }
}