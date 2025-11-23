import java.util.Scanner;

public class FactorialExample {
    // Recursive method
    static int factorialRecursive(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * factorialRecursive(n - 1);
    }

    // Iterative method
    static int factorialIterative(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++)
            result *= i;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Factorial (Recursive): " + factorialRecursive(num));
        System.out.println("Factorial (Iterative): " + factorialIterative(num));
    }
}
