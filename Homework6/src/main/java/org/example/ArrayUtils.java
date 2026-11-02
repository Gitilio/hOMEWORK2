package org.example;

public class ArrayUtils {
    public static <T> int findFirst(T[] array, T element) {
        if (array == null) {
            return -1;
        }
        for (int i = 0; i < array.length; i++) {
            if (element == null) {
                if (array[i] == null) {
                    return i;
                }
            }
            else if (element.equals(array[i])) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        // пример использования
        final String[] names = {"Alice", "Bob", "Charlie"};
        int index = ArrayUtils.findFirst(names, "Bob"); // Ожидаем: 1
        System.out.println(index);
        index = ArrayUtils.findFirst(names, "Alice"); // Ожидаем: 0
        System.out.println(index);
        index = ArrayUtils.findFirst(names, "Charlie"); // Ожидаем: 2
        System.out.println(index);
        index = ArrayUtils.findFirst(names, "Alex"); // Ожидаем: -1
        System.out.println(index);
        index = ArrayUtils.findFirst(names, null); // Ожидаем: -1
        System.out.println(index);

        final String[] namesNull = {};
        index = ArrayUtils.findFirst(namesNull, "Bob"); // Ожидаем: -1
        System.out.println(index);
        index = ArrayUtils.findFirst(namesNull, null); // Ожидаем: -1
        System.out.println(index);

        final String[] namesWithNull = {"Alice", "Bob", "Charlie", null};
        index = ArrayUtils.findFirst(namesWithNull, null); // Ожидаем: 3
        System.out.println(index);
        index = ArrayUtils.findFirst(namesWithNull, "Charlie"); // Ожидаем: 2
        System.out.println(index);

        index = ArrayUtils.findFirst(null, null); // Ожидаем: -1
        System.out.println(index);
        index = ArrayUtils.findFirst(null, "Charlie"); // Ожидаем: -1
        System.out.println(index);

    }
}