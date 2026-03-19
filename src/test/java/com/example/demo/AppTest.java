package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class AppTest 
{
 
    @Test
    public void testSumTwoNumbers()
    {
        ClassroomDemo classroomDemo = new ClassroomDemo();
        int a = 20, b = 20;
        int expectedSum = a + b;
        classroomDemo.sumTwoNumbers(a, b);
        int actualSum = classroomDemo.getSum();
        assertTrue(expectedSum == actualSum, "The sum should be " + expectedSum);
    }

    @Test
    public void testIncorrectSumTwoNumbers()
    {
        ClassroomDemo classroomDemo = new ClassroomDemo();
        int a = 20, b = 20;
        int expectedSum = a + b; // Intentionally incorrect expected sum
        classroomDemo.sumTwoNumbers(a, b);
        int actualSum = classroomDemo.getSum();
        assertTrue(expectedSum == actualSum, "The sum should be " + expectedSum);
    }
}
