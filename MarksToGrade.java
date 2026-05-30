import java.util.Scanner;

public class MarksToGrade {
    public static String grade(int marks) {
        if (marks >= 91 && marks <= 100) return "AA";
        if (marks >= 81 && marks <= 90) return "AB";
        if (marks >= 71 && marks <= 80) return "BB";
        if (marks >= 61 && marks <= 70) return "BC";
        if (marks >= 51 && marks <= 60) return "CD";
        if (marks >= 41 && marks <= 50) return "DD";
        if (marks <= 40) return "Fail";
        return "Invalid";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (out of 100): ");
        int marks = sc.nextInt();

        System.out.println("Grade: " + grade(marks));
        sc.close();
    }
}

