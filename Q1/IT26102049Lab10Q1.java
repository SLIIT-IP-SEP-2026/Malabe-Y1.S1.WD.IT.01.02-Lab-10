import java.util.Scanner;

public class IT26102049Lab10Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter mark: ");
        int mark = input.nextInt();

        // 1. Verify mark is within 0 to 100 inclusive
        assert mark >= 0 && mark <= 100 : "Invalid Mark";

        System.out.println("Mark is Validated");

        // 2. Determine the letter grade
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

        // 3. Verify the assigned grade matches the mark
        assert (mark >= 75 && grade == 'A') ||
               (mark >= 60 && mark <= 74 && grade == 'B') ||
               (mark >= 50 && mark <= 59 && grade == 'C') ||
               (mark >= 40 && mark <= 49 && grade == 'D') ||
               (mark < 40 && grade == 'F') : "Incorrect Grade Assigned";

        System.out.println("The Grade for the Assigned Mark is " + grade);

        
    }
}
