package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class StudentRegisterTests {

    private Map<Integer, Student> hashMap;
    private NavigableMap<Integer, Student> treeMap;

    @BeforeEach
    void setUp() {
        hashMap = StudentRegister.createHashRegistry();
        treeMap = StudentRegister.createDescendingRegistry();
        addAll(new Student(12, "Petr", 7.3), new Student(40, "Petr", 10.0),
                new Student(3, "Petr", 2.5), new Student(25, "Petr", 9.1),
                new Student(7, "Petr", 5.7));
    }

    private void addAll(Student... students) {
        for (Student s : students) {
            hashMap.put(s.id(), s);
            treeMap.put(s.id(), s);
        }
    }

    @Test
    void rangeIncludesBothBoundaries() {
        List<Student> result = StudentRegister.findStudentsByGradeRange(hashMap, 5.7, 9.1);
        assertEquals(3, result.size());
        assertTrue(result.contains(hashMap.get(7)));
        assertTrue(result.contains(hashMap.get(12)));
        assertTrue(result.contains(hashMap.get(25)));
    }

    @Test
    void rangeWithNoMatchesReturnsEmptyList() {
        assertTrue(StudentRegister.findStudentsByGradeRange(hashMap, 2.6, 5.6).isEmpty());
    }

    @Test
    void rangeOnEmptyMapReturnsEmptyList() {
        assertTrue(StudentRegister.findStudentsByGradeRange(new HashMap<>(), 0.0, 10.0).isEmpty());
    }

    @Test
    void rangeResultIsNewListAndMapIsUntouched() {
        List<Student> result = StudentRegister.findStudentsByGradeRange(hashMap, 0.0, 10.0);
        result.clear();
        assertEquals(5, hashMap.size());
    }

    @ParameterizedTest
    @CsvSource({"6.8,3.2", "-1.5,4.0", "2.0,10.7"})
    void invalidRangeThrows(double min, double max) {
        assertThrows(IllegalArgumentException.class,
                () -> StudentRegister.findStudentsByGradeRange(hashMap, min, max));
    }

    @Test
    void topNReturnsLargestIdsInDescendingOrder() {
        List<Student> result = StudentRegister.getTopNStudentsById(treeMap, 2);
        assertEquals(2, result.size());
        assertEquals(40, result.get(0).id());
        assertEquals(25, result.get(1).id());
    }

    @Test
    void topNLargerThanSizeReturnsAll() {
        List<Student> result = StudentRegister.getTopNStudentsById(treeMap, 1000);
        assertEquals(5, result.size());
        assertEquals(3, result.get(4).id());
    }

    @Test
    void topNZeroReturnsEmptyList() {
        assertTrue(StudentRegister.getTopNStudentsById(treeMap, 0).isEmpty());
    }

    @Test
    void topNOnEmptyMapReturnsEmptyList() {
        assertTrue(StudentRegister.getTopNStudentsById(StudentRegister.createDescendingRegistry(), 10).isEmpty());
    }

    @Test
    void negativeNThrows() {
        assertThrows(IllegalArgumentException.class, () -> StudentRegister.getTopNStudentsById(treeMap, -10));
    }

    @Test
    void ascendingMapIsRejected() {
        NavigableMap<Integer, Student> ascending = new TreeMap<>();
        ascending.putAll(treeMap);
        assertThrows(IllegalArgumentException.class, () -> StudentRegister.getTopNStudentsById(ascending, 15));
    }

    @Test
    void topNResultIsNewListAndMapIsUntouched() {
        List<Student> result = StudentRegister.getTopNStudentsById(treeMap, 46);
        result.clear();
        assertEquals(5, treeMap.size());
    }
}