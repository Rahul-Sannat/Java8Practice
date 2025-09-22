package org.javacontrolflow;

import java.util.Arrays;
import java.util.List;

public class MethodReferenceMain {
    public static void print(String s) {
        System.out.println(s);
    }

    public static void main(String[] args) {
        List<String> students = Arrays.asList("Rahul", "Palash");
        students.forEach(x -> System.out.println(x));
        students.forEach(MethodReferenceMain::print); //We can use this method reference in place of lambda expression used above that is performing the same task

//        MethodReferenceMain test = new MethodReferenceMain(); // Or we can create object of the class and reference the method like this as well
//        students.forEach(test::print);l
    }
}
