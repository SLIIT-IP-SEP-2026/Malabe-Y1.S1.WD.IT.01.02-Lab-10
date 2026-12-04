import java.util.Scanner;

public class IT26102492Lab10Q1A {

    public static void main(String[] args) {
	
	    int mark;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the mark(0-100): ");
        mark = input.nextInt();
        
		assert (mark >= 0 && mark <=100) : "Invalid mark";
		
		System.out.print("Mark is Validated");
		
    }
}
