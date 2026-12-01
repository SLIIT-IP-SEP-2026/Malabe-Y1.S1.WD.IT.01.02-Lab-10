import java.util.Scanner;
public class IT26102460Lab10Q1{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		char grade;
		
		System.out.print("Enter mark (0 to 100): ");
		int mark = input.nextInt();
		
		assert mark >= 0 && mark <= 100: "Invalid Mark";
		
		if(mark >= 75){
			grade = 'A';
		}
		else if(mark >= 60 && mark <= 74){
			grade = 'B';
		}
		else if(mark >= 50 && mark <= 59){
			grade = 'C';
		}
		else if(mark >= 40 && mark <= 49){
			grade = 'D';
		}
		else{
			grade = 'F';
		}
		
		assert (
            (mark >= 75 && grade == 'A') ||
            (mark >= 60 && mark < 75 && grade == 'B') ||
            (mark >= 50 && mark < 60 && grade == 'C') ||
            (mark >= 40 && mark < 50 && grade == 'D') ||
            (mark < 40 && grade == 'F')
        ) : "Incorrect Grade Assigned";
		
		System.out.println("Mark is Validated");
        System.out.println("The Grade for the entered Mark is: " + grade);


	}

}