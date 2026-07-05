package JavaInterview;

import java.util.Scanner;

public class SwapNumbers {

    // 1️⃣ Method 1: Using Addition and Subtraction
    public static void swapUsingAddSub(int a, int b) {
        System.out.println("\n👉 Using Addition and Subtraction:");
        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // Swap logic
        a = a + b;  // Sum of both numbers stored in 'a'
        b = a - b;  // Subtract new 'b' from sum → gives original 'a'
        a = a - b;  // Subtract new 'b' from sum → gives original 'b'

        System.out.println("After swapping:  a = " + a + ", b = " + b);
    }

    // 2️⃣ Method 2: Using Multiplication and Division
    public static void swapUsingMulDiv(int a, int b) {
        System.out.println("\n👉 Using Multiplication and Division:");
        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // Works only when both 'a' and 'b' are non-zero
        a = a * b;  // Product stored in 'a'
        b = a / b;  // Divide product by original 'b' → gives original 'a'
        a = a / b;  // Divide product by new 'b' → gives original 'b'

        System.out.println("After swapping:  a = " + a + ", b = " + b);
    }

    // 3️⃣ Method 3: Using Bitwise XOR
    public static void swapUsingXOR(int a, int b) {
        System.out.println("\n👉 Using Bitwise XOR:");
        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // XOR swapping (no overflow risk)
        a = a ^ b;  // a now holds XOR of both
        b = a ^ b;  // b becomes original a
        a = a ^ b;  // a becomes original b

        System.out.println("After swapping:  a = " + a + ", b = " + b);
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        // Call all three methods
        swapUsingAddSub(a, b);
        swapUsingMulDiv(a, b);
        swapUsingXOR(a, b);

        sc.close();
    }
}

