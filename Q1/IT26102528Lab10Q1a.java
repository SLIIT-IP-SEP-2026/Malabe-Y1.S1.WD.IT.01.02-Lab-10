import java.util.Scanner;

public class IT26102528Lab10Q1a {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the mark (0-100): ");
        int mark = input.nextInt();

        // Check if mark is within 0 to 100 (inclusive)
        assert (mark >= 0 && mark <= 100) : "Invalid Mark";

        System.out.println("Mark is Validated");

        input.close();
    }
}