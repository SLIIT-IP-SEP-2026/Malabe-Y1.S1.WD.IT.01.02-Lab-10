import java.util.Scanner;

public class IT26102641Lab10Q1{
	public static void main(String[]args){
	
	 // Create a Scanner object for input
	 
	 Scanner input = new Scanner(System.in);
	 
	 System.out.println();
	 System.out.print("Enter the mark(0-100): ");
	 int mark = input.nextInt();
	 
	 // First Assertion - To check if the mark is in the Valid Range
	 
	 assert(mark>=0 && mark<=100): "Invalid mark";
	 System.out.println("Mark is Validated");
	 
	 // Calculate the Grade
	 char grade;
	 
	 if(mark>=75) {
		 grade = 'A';
	 }
	 if else(mark>=60) {
		 grade = 'B';
	 }
	 if else(mark>=50) {
		 grade = 'C';
	 }
	 if else(mark>=40) {
		 grade = 'D';
	 }
	 else {
		 grade = 'F';
	 }
	 
	 // Second Assertion - Check if the assigned grade is correct
	 
	 assert (grade == 'A' && mark >= 75)
			||(grade == 'B' && mark >= 60 && mark <= 74)
			||(grade == 'C' && mark >= 50 && mark <= 59)
			||(grade == 'D' && mark >= 40 && mark <= 49)
			||(grade == 'F' && mark < 40) : "Incorrect Grade assigned";
			
	System.out.println();
	System.out.println("The Grade for the Entered Mark is: " + grade);

	}
}