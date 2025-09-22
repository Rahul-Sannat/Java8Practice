package org.javacontrolflow;

import java.util.function.Function;

public class FunctionChaining {
    public static void main(String[] args) {
        Function<Integer, Integer> function1 = x -> x * 2;
        Function<Integer, Integer> function2 = x -> x * x * x;

        //andThen
        System.out.println(function1.andThen(function2).apply(3));
        System.out.println(function2.andThen(function1).apply(3));

        //compose (performs same as function2.andThen(function1), just reverses the function
        System.out.println(function1.compose(function2).apply(3));

        //Identity (It returns the same value what we give as input)
        Function<Integer, Integer> identityFunction = Function.identity();
        System.out.println(identityFunction.apply(3));
    }
}
