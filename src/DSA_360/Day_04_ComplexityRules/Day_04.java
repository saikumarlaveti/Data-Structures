package DSA_360.Day_04_ComplexityRules;

public class Day_04 {
    public static void sequentialLoops(int n) {

        // First loop
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }

        // Second loop
        for (int j = 1; j <= n * n; j++) {
            System.out.println(j);
        }
    }
    public static void main(String[] args) {

    }
}
