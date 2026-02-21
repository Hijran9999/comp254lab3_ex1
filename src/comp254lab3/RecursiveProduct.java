//package comp254lab3;
//
//import java.util.Scanner;
//
///*
// * Lab Assignment #3 – Using Recursion
// * Exercise 1
// * 
// * Purpose:
// * This program computes the product of two positive integers (m and n)
// * using a recursive algorithm that only uses addition and subtraction.
// * 
// * Algorithm Explanation:
// * Multiplication can be defined as repeated addition.
// * 
// * For example:
// * 4 × 3 = 4 + 4 + 4
// * 
// * Recursively, we define:
// * 
// * multiply(m, n) =
// *      0                        if n == 0   (Base Case)
// *      m + multiply(m, n - 1)   otherwise   (Recursive Case)
// * 
// * The function repeatedly subtracts 1 from n (counting down)
// * and adds m each time until n reaches 0.
// * 
// * This satisfies the requirement of:
// *  - Using subtraction to count down
// *  - Using addition to compute the result
// *  - Implementing a proper recursive algorithm
// */
//
//public class RecursiveProduct {
//
//    /*
//     * Recursive method to compute m × n
//     * 
//     * @param m First positive integer
//     * @param n Second positive integer
//     * @return The product m × n
//     */
//    public static int multiply(int m, int n) {
//
//        // -------------------------
//        // Base Case
//        // -------------------------
//        // If n becomes 0, multiplication result is 0
//        // because any number multiplied by 0 equals 0
//        if (n == 0) {
//            return 0;
//        }
//
//        // -------------------------
//        // Recursive Case
//        // -------------------------
//        // Add m to the result of multiply(m, n - 1)
//        // We subtract 1 from n each recursive call
//        return m + multiply(m, n - 1);
//    }
//
//    public static void main(String[] args) {
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("=================================");
//        System.out.println("   Recursive Product Calculator  ");
//        System.out.println("=================================");
//
//        // Ask user for first number
//        System.out.print("Enter first positive integer (m): ");
//        int m = scanner.nextInt();
//
//        // Ask user for second number
//        System.out.print("Enter second positive integer (n): ");
//        int n = scanner.nextInt();
//
//        // Input validation to ensure positive integers
//        if (m < 0 || n < 0) {
//            System.out.println("Error: Please enter positive integers only.");
//        } else {
//            // Call recursive method
//            int result = multiply(m, n);
//
//            // Display final result
//            System.out.println("---------------------------------");
//            System.out.println("Result: " + m + " x " + n + " = " + result);
//        }
//
//        scanner.close();
//    }
//
//Performs multiplication using repeated addition


// Implements a recursive algorithm
//}






package comp254lab3;

import java.util.Scanner;

public class RecursiveProduct {

    /**
     * Recursive method to compute the product of two positive integers
     * using only addition and subtraction.
     *
     * @param m First positive integer
     * @param n Second positive integer
     * @return Product m * n
     */
    public static int multiply(int m, int n) {

        // Ensure that recursion counts down the smaller number to optimize
        if (n < m) {// Decreases n by 1 in each recursive call
            return multiply(n, m); // swap m and n
        }

        // Base Case: if n reaches 0, product is 0  Stops when n = 0 (base case)
        if (n == 0) {
            return 0;
        }

        // Recursive Case: add m and recurse with n-1 and implements a recursive algorithm
        return m + multiply(m, n - 1);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("   Recursive Product Calculator  ");
        System.out.println("=================================");

        System.out.print("Enter first positive integer (m): ");
        int m = scanner.nextInt();

        System.out.print("Enter second positive integer (n): ");
        int n = scanner.nextInt();

        // Input validation
        if (m <= 0 || n <= 0) {
            System.out.println("Error: Please enter positive integers only.");
        } else {
            int result = multiply(m, n);
            System.out.println("---------------------------------");
            System.out.println("Result: " + m + " x " + n + " = " + result);
        }

        scanner.close();
    }
}
