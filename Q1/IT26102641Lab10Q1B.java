import java.util.Scanner;

public class IT26102641Lab10Q1B{
	public static void main(String[]args){
 
    Scanner input = new Scanner(System.in);
 // Calculate the Grade
	 char grade;
	 
	System.out.print("Enter the mark(0-100): ");
	 
	  
	int mark = input.nextInt();
	 
	if(mark>=75) {
		 grade = 'A';
	 }
	else if (mark>=60) {
		 grade = 'B';
	 }
	else if (mark>=50) {
		 grade = 'C';
	 }
	 else if(mark>=40) {
		 grade = 'D';
	 }
	 else {
		 grade = 'F';
	 }
	 
	 // Second Assertion - Check if the assigned grade is correct
	 
	 assert (mark >= 75 && grade == 'A')
			||(mark >= 60 && mark <= 74 && grade == 'B')
			||(mark >= 50 && mark <= 59 && grade == 'C')
			||(mark >= 40 && mark <= 49 && grade == 'D')
			||(mark < 40 && grade == 'F') : "Incorrect Grade assigned";
			
	System.out.println();
	System.out.println("The mark is validted.");
	System.out.println("The Grade for the Entered Mark is: " + grade);

	}
}