import java.util.Scanner;

public class IT26102730Lab10B{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a mark: ");
        double mark = scanner.nextDouble();

        validateMark(mark);
        System.out.println("Mark is Validated");

        scanner.close();
    }

    public static void validateMark(double mark) {
        assert (mark >= 0 && mark <= 100) : "Invalid Mark";
    }
}