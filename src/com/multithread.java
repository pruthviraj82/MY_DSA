package com;

class Employee extends Thread {

    @Override
    public void run() {

        System.out.println("Running : " + Thread.currentThread().getName());

        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + " : " + i);

            try {
                Thread.sleep(600); // Sleep for 600 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class multithread {

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.start();   // Starts a new thread

        System.out.println("Running : " + Thread.currentThread().getName());

        for (int i = 0; i < 5; i++) {

            System.out.println(Thread.currentThread().getName() + " : " + i);

            try {
                Thread.sleep(600);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}