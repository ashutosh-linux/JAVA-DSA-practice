import java.util.Scanner;

public class Factorial {
    public static long Factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println(n + "! = " + Factorial(n));
        sc.close();
    }
}

