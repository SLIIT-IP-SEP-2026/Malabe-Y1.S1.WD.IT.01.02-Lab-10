import java.util.Scanner;
	public class IT26102649Lab10Q1A{
		public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter mark: ");
		int mark = input.nextInt();
		
		assert(mark>=0 && mark<=100): "Invalid mark";
		System.out.print("Your mark is validated");
		
		}
	}