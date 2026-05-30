import java.util.Scanner;

public class TripletPythagorean {
    public static boolean isPythagoreanTriplet(int a, int b, int c) {
        int x = Math.max(a, Math.max(b, c));
        int y;
        int z;

        // remaining two numbers
        if (x == a) {
            y = b; z = c;
        } else if (x == b) {
            y = a; z = c;
        } else {
            y = a; z = b;
        }

        return y * y + z * z == x * x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (isPythagoreanTriplet(a, b, c)) {
            System.out.println("It is a Pythagorean triplet");
        } else {
            System.out.println("It is not a Pythagorean triplet");
        }

        sc.close();
    }
}

