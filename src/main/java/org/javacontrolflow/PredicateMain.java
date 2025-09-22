package org.javacontrolflow;

import java.util.function.Predicate;

public class PredicateMain {
    public static void main(String[] args) {
//        Predicate<Integer> predicate = x -> x%2 == 0;
//        System.out.println(predicate.test(5));

//        Predicate<String> startsWithLetterR = x -> x.toLowerCase().charAt(0) == 'r';
//        Predicate<String> endsWithLetterL = x -> x.toLowerCase().charAt(x.length() - 1) == 'l';
//        Predicate<String> predicate = startsWithLetterR.and(endsWithLetterL);
//        System.out.println(predicate.test("rahul"));
//        System.out.println(startsWithLetterR.and(endsWithLetterL).test("vipul"));

//        Predicate<String> startsWithLetterR = x -> x.toLowerCase().charAt(0) == 'r';
//        Predicate<String> endsWithLetterL = x -> x.toLowerCase().charAt(x.length() - 1) == 'l';
//        Predicate<String> predicate = startsWithLetterR.or(endsWithLetterL);
//        System.out.println(predicate.test("Rahul"));
//        System.out.println(startsWithLetterR.or(endsWithLetterL).test("vipul"));

//        Predicate<String> startsWithLetterR = x -> x.toLowerCase().charAt(0) == 'r';
//        Predicate<String> endsWithLetterL = x -> x.toLowerCase().charAt(x.length() - 1) == 'l';
        Predicate<Object> predicate = Predicate.isEqual("rahul");
        System.out.println(predicate.test("rahul"));
//        System.out.println(startsWithLetterR.negate().test("rahul"));
    }
}
