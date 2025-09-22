package org.javacontrolflow;

//Using Lambda for Runnable Interface
public class Main {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            for(int i=0; i<10; i++) {
                System.out.println("Numbers " + i);
            }
        };
        Thread thread = new Thread(runnable);
        thread.start();

    }
}