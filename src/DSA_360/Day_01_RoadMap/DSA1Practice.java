package DSA_360.Day_01_RoadMap;

import java.util.Scanner;

public class DSA1Practice {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Step 1: Read input
        int n = scanner.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        // Step 2: Call solution method
        int result = calculateSum(numbers);

        // Step 3: Display output
        System.out.println("Sum: " + result);

        scanner.close();
    }

    // Problem-solving method
    public static int calculateSum(int[] numbers) {

        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
}