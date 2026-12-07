import java.util.Scanner;

public class IT26102528Lab10Q1b {

    public static char calculateGrade(int mark) {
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

        return grade;
    }

    public static void verifyGrade(int mark, char grade) {
        if (mark >= 75 && mark <= 100) {
            assert grade == 'A' : "Incorrect Grade Assigned";
        } else if (mark >= 60 && mark <= 74) {
            assert grade == 'B' : "Incorrect Grade Assigned";
        } else if (mark >= 50 && mark <= 59) {
            assert grade == 'C' : "Incorrect Grade Assigned";
        } else if (mark >= 40 && mark <= 49) {
            assert grade == 'D' : "Incorrect Grade Assigned";
        } else if (mark >= 0 && mark <= 39) {
            assert grade == 'F' : "Incorrect Grade Assigned";
        } else {
            assert false : "Incorrect Grade Assigned";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the mark (0-100): ");
        int mark = input.nextInt();

        // Part (a): Validate mark range (0 to 100 inclusive)
        assert (mark >= 0 && mark <= 100) : "Invalid Mark";
        System.out.println("Mark is Validated");

        // Part (b): Determine and verify grade
        char grade = calculateGrade(mark);
        verifyGrade(mark, grade);

        System.out.println("The Grade for the Entered Mark is: " + grade);

        input.close();
    }
}