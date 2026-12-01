import java.util.Scanner;
public class IT26102421Lab10Q1{
	public static void main(String[] args){
		
		Scanner input=new Scanner(System.in);
		
		 System.out.print("Enter the mark(0-100): ");
		 int Mark=input.nextInt();
		 
		 assert (Mark<=100 && Mark>=0): "Invalid mark";
		 System.out.println("Mark is validated");
		 
		 char grade;
		 
		 if(Mark>=75){
			 grade='A';
		 }
		 
		 else if(Mark>=60){
			 grade='B';
		 }
		 
		 else if(Mark>=50){
			 grade='C';
		 }
		 
		 else if(Mark>=40){
			 grade='D';
		 }
		 else{
			 grade='F';
		 }
		 
		 assert(
		 (Mark>=75 && grade=='A')||
		 (Mark>=60 && Mark<=74 && grade=='B')||
		 (Mark>=50 && Mark<=59 && grade=='C')||
		 (Mark>=40 && Mark<=49 && grade=='D')||
		 (Mark>=0 && Mark<40 && grade=='F')): "Incorrect Grade Assigned";
		 
		 System.out.println();
		 System.out.print("The grade for the entered mark is: "+ grade);
		 
	}
}