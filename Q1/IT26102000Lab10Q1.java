import java.util.Scanner;

public class IT26102000Lab10Q1{
	
	public static void main(String[] args){
		
		double mark;
		char grade; 
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the mark123 (0 - 100): ");
		mark = input.nextDouble();
		
		assert (mark >= 0 && mark <= 100): "Invalid mark";
		
		
		System.out.println("\nMark is Validated");
		
	
	
		if(mark >= 75){
			
			grade = 'A';
		}
		
		else if(mark >= 60){
			
			grade = 'B';
		}
		
		else if(mark >= 50){
			grade = 'C';
		}
		
		else if(mark >= 40){
			grade = 'D';
		}
		
		else{
			grade = 'F';
		}
		
		assert ((grade == 'A' && mark >=75)
		         || (grade == 'C' && mark >=50 && mark <60)
				 || (grade == 'D' && mark >=40 && mark <50) 
				 || (grade == 'F' && mark <40)): "Invalid grade assaigned";
		
		System.out.println("The grade for the entered mark is: " +grade);
		
		
	}
}