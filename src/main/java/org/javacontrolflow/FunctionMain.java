package org.javacontrolflow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class FunctionMain {
    public static void main(String[] args) {
        Function<String, Integer> function = x -> x.length();
        Function<String, String> function2 = s -> s.substring(0,3);
        Function<List<Student>, List<Student>> list = li -> {
            List<Student> result = new ArrayList<>();
          for(Student s : li) {
              if(function2.apply(s.getName()).equalsIgnoreCase("Rah")) {
                  result.add(s);
              }
          }
          return result;
        };

        Student s1 = new Student(1, "Rahul");
        Student s2 = new Student(2, "Rahish");
        Student s3 = new Student(3, "Rajnish");
        List<Student> students = Arrays.asList(s1, s2, s3);
        List<Student> filteredStudent = list.apply(students);
        System.out.println(filteredStudent);

    }
}
