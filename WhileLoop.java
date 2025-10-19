package vu.whileloop;

import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            final double RATE = 0.05; // 5% interest rate
            
            System.out.println("=== Elite SACCO Investment Calculator (While Loop) ===");
            System.out.print("Enter number of teachers: ");
            int teachers = input.nextInt();
            
            int i = 1;
            while (i <= teachers) {
                System.out.println("\nTeacher " + i + ":");
                System.out.print("Enter principal amount: ");
                double principal = input.nextDouble();
                
                System.out.print("Enter time in years: ");
                double time = input.nextDouble();
                
                double total = principal * (1 + RATE * time);
                System.out.printf("Total value after %.1f years = %.2f%n", time, total);
                
                i++; // move to next teacher
            }
            
            System.out.println("\nAll teacher investments processed successfully!");
        } // 5% interest rate
    }
}
