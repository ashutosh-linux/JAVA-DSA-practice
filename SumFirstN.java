import java.util.Scanner;

public class SumFirstN {
    public static long sumFirstN(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");
        return (long) n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println("Sum of first " + n + " natural numbers = " + sumFirstN(n));
        sc.close();
    }
}

