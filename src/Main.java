import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter mark for Java: ");
        double javaMark = input.nextDouble();

        System.out.print("Enter mark for Mathematics: ");
        double mathMark = input.nextDouble();

        System.out.print("Enter mark for Networking: ");
        double networkingMark = input.nextDouble();

        double average = (javaMark + mathMark + networkingMark) / 3.0;

        String grade;
        if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\nStudent: " + name);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Grade: " + grade);

        input.close();
    }
}
