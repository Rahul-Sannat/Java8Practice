package org.javacontrolflow;

import java.util.*;

public class StudentMain {
    public static void main(String args[]) {
        Student student = new Student(1, "Rahul");
        Student student1 = new Student(2, "Palash");
        Student student2 = new Student(3, "Aastha");
        List<Student> st = new ArrayList<Student>();
        st.add(student);
        st.add(student1);
        st.add(student2);
        Collections.sort(st, (a,b) -> b.id - a.id);
        System.out.println(st);
    }
}
