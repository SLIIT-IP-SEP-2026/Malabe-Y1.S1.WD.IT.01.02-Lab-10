import java.util.Scanner;
public class IT26102405Lab10Q1 {
	
	// method that checks grade based on input marks
	public static char findGrades(int marks) {
		if (marks < 40) {
			return 'F';
		}
		else if (marks < 50) {
			return 'D';
		}
		else if (marks < 60) {
			return 'C';
		}
		else if (marks < 75) {
			return 'B';
		}
		else {
			return 'A';
		}
	}

	public static void main(String[] args) {

		// initializes the objects and variables
		Scanner input = new Scanner(System.in);
		int marks;
		char grades;
		
		// gets marks as input from user
		System.out.print("Enter the mark (0 - 100): ");
		marks = input.nextInt();
		
		// tests if input marks is within valid range
		assert (marks >= 0) : "Invalid Mark";
		assert (marks <= 100) : "Invalid Mark";
		
		// Statement is printed if input marks pass assert test
		System.out.println();
		System.out.println("Mark is Validated");
		
		// gets grade by passing input marks into method findGrades()
		grades = findGrades(marks);
		
		// tests whether the calculated grades are correct based on marks
		assert ((marks < 40) && (grades == 'F'))||
			((marks >= 40 && marks < 50) && (grades == 'D'))||
			((marks >= 50 && marks < 60) && (grades == 'C'))||
			((marks >= 60 && marks < 75) && (grades == 'B'))||
			((marks <= 100 && marks >= 75) && (grades == 'A')) : "Incorrect Grade Assigned";
		
		// outputs final grade
		System.out.println("The Grade for the Entered Mark is: " + grades);

	}

}