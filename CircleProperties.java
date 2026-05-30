import java.util.Scanner;

public class CircleProperties {
    public static double circumference(double r) {
        return 2 * Math.PI * r;
    }

    public static double area(double r) {
        return Math.PI * r * r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        System.out.println("Circumference: " + circumference(r));
        System.out.println("Area: " + area(r));

        sc.close();
    }
}

