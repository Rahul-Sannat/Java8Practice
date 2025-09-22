package org.javacontrolflow;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

//To recall all functionalo interface and combine them
public class SupplierMain {
    public static void main(String[] args) {
        Supplier<Integer> supplier = () -> 100;
        System.out.println(supplier);
        Predicate<Integer> predicate = x -> x % 2 == 0;
        Consumer<Integer> consumer = x -> System.out.println(x);
        Function<Integer, Integer> function = x -> x * x * x;

        if(predicate.test(supplier.get())) {
            consumer.accept(function.apply(2));
        }
    }
}
