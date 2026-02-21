import java.util.Scanner;

public class LabPart1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        // Q1: Print 1 to N
        for (int i = 1; i <= n; i++) System.out.print(i + " ");
        
        // Q2: Multiples of 3
        for (int i = 1; i <= n; i++) if (i % 3 == 0) System.out.print(i + " ");

        // Q3: Factorial
        long fact = 1;
        for (int i = 1; i <= n; i++) fact *= i;
        System.out.println("Factorial: " + fact);

        // Q4: Even Numbers 1 to N
        for (int i = 1; i <= n; i++) if (i % 2 == 0) System.out.print(i + " ");

        // Q5: Sum of Odd Numbers
        int oddSum = 0;
        for (int i = 1; i <= n; i++) if (i % 2 != 0) oddSum += i;
        System.out.println("Sum of Odd: " + oddSum);
    }
}