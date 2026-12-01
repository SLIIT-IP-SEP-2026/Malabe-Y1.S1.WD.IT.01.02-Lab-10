import java.util.Scanner;

public class IT26102730Lab10A {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a mark: ");
        double mark = scanner.nextDouble();

        assert (mark >= 0 && mark <= 100) : "Invalid Mark";

        System.out.println("Mark is Validated");

        scanner.close();
    }
}