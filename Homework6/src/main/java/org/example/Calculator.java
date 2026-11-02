package org.example;

public class Calculator<T extends Number> {
    public double sum(T a, T b) {
        if(a==null || b==null){
            return Double.NaN;
        }
        return a.doubleValue()+ b.doubleValue();
    }

    public double subtract(T a, T b) {
        if(a==null || b==null){
            return Double.NaN;
        }
        return a.doubleValue() - b.doubleValue();
    }

    public double multiply(T a, T b) {
        if(a==null || b==null){
            return Double.NaN;
        }
        return a.doubleValue() * b.doubleValue();
    }

    public double divide(T a, T b) {
        if(a==null || b==null || b.doubleValue()==0.0){
            return Double.NaN;
        }
        return a.doubleValue() / b.doubleValue();
    }
    // реализуйте остальные методы согласно требованиям

    public static void main(String[] args) {
        // пример использования
        final Calculator<Integer> intCalc = new Calculator<>();
        System.out.println(intCalc.sum(5, 3)); // 8.0
        System.out.println(intCalc.subtract(3, 5)); // -2.0

        System.out.println(intCalc.subtract(null, 3)); // NaN
        System.out.println(intCalc.subtract(3, null)); // NaN
        System.out.println(intCalc.subtract(null, null)); // NaN

        System.out.println(intCalc.sum(null, 3)); // NaN
        System.out.println(intCalc.sum(3, null)); // NaN
        System.out.println(intCalc.sum(null, null)); // NaN

        System.out.println(intCalc.divide(null, 3)); // NaN
        System.out.println(intCalc.divide(3, null)); // NaN
        System.out.println(intCalc.divide(null, null)); // NaN

        System.out.println(intCalc.multiply(null, 3)); // NaN
        System.out.println(intCalc.multiply(3, null)); // NaN
        System.out.println(intCalc.multiply(null, null)); // NaN

        System.out.println(intCalc.divide(3, 3)); // 1.0
        System.out.println(intCalc.divide(3, 2)); // 1.5

        System.out.println(intCalc.divide(3, 0)); // NaN
        System.out.println(intCalc.multiply(3, 2)); // 6.0

        final Calculator<Double> doubleCalc = new Calculator<>();
        System.out.println(doubleCalc.sum(5.2, 3.4)); // 8.6
        System.out.println(doubleCalc.subtract(3.5, 5.5)); // -2.0
        System.out.println(doubleCalc.divide(3.9, 3.9)); // 1.0
        System.out.println(doubleCalc.divide(3.9, 1.3)); // 3.0
        System.out.println(doubleCalc.multiply(3.4, 2.5)); // 8.5
    }
}