package com.example.demo;

public class ClassroomDemo {
    private int sum = sumTwoNumbers(10, 20);

    public int sumTwoNumbers(int a, int b){
        sum = a + b;
        System.out.println("Sum: " + sum);
        return sum;
    }

    public int getSum() {
        return sum;
    }
    
}
