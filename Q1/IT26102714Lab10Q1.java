import java.util.Scanner;

public class IT26102714Lab10Q1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter the mark (0 - 100): ");
        int mark = scanner.nextInt();

        // Part (a): Assert that the mark is within 0 to 100 (inclusive)
        assert (mark >= 0 && mark <= 100) : "Invalid Mark";
        System.out.println("Mark is Validated");

        // Part (b): Determine the letter grade
        char grade;
        if (mark >= 75) {
            grade = 'A';
        } else if (mark >= 60) {
            grade = 'B';
        } else if (mark >= 50) {
            grade = 'C';
        } else if (mark >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // Assert that a valid grade character was assigned
        assert (grade == 'A' || grade == 'B' || grade == 'C' || grade == 'D' || grade == 'F') : "Incorrect Grade Assigned";

        // Display the final grade
        System.out.println("The Grade for the Entered Mark is: " + grade);

        scanner.close();
    }
}
