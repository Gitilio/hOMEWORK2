package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        final Pair<String, Integer> pair = new Pair<>("Age", 25);
        System.out.println(pair); // Ожидаем: Pair{key=Age, value=25}
        final Pair<Integer, String> swapped = pair.swap();

        System.out.println(swapped); // Ожидаем: Pair{key=25, value=Age}
        final Pair<Object, Object> nullPair = new Pair<>(null, null);

        System.out.println(nullPair); // Ожидаем: Pair{key=null, value=null}
        final Pair<Object, Object> nullSwapped = nullPair.swap();

        System.out.println(nullSwapped); // Ожидаем: Pair{key=null, value=null}
    }
}