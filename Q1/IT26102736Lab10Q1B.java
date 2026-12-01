import java.util.Scanner;

public class IT26102736Lab10Q1B {

    public static void main(String[] args) {

		int mark;
		String grade;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the mark(0-100): ");
        mark = input.nextInt();
       
			assert (mark >= 0 && mark <=100) : "Invalid mark";
		
	
	
			if(mark >= 75){
				grade = "A";
			}
	
			else if(mark >= 60){
				grade = "B";
			}
	
			else if(mark >= 50){
				grade = "C";
			}
	
			else if(mark >= 40){
				grade = "D";
			}
			else {
				grade = "F";
			}
	
			
			assert	(mark >= 75 && grade == "A")||
					(mark >= 60 && grade == "B")||
					(mark >= 50 && grade == "C")||
					(mark >= 40 && grade == "D")||
					(mark < 40 && grade == "F"): "Incorrect Grade";
	
			System.out.println();
			System.out.println("Mark is Validated");
			System.out.println("The Grade for the Entered Mark is: " + grade);
    }
}