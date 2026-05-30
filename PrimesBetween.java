import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrimesBetween {
    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static List<Integer> primesBetween(int start, int end) {
        int s = Math.min(start, end);
        int e = Math.max(start, end);

        List<Integer> primes = new ArrayList<>();
        for (int i = s; i <= e; i++) {
            if (isPrime(i)) primes.add(i);
        }
        return primes;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start and end: ");
        int start = sc.nextInt();
        int end = sc.nextInt();

        List<Integer> primes = primesBetween(start, end);

        System.out.println("Prime numbers:");
        for (int p : primes) {
            System.out.print(p + " ");
        }
        System.out.println();

        sc.close();
    }
}

