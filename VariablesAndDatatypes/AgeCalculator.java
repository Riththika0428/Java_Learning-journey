import java.util.Scanner;

public class AgeCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int CURRENT_YEAR = 2026;

        System.out.print("Enter your birth year: ");
        int birthYear = scanner.nextInt();

        int age = CURRENT_YEAR - birthYear;

        System.out.println("Your age is: " + age);

        scanner.close();
    }
}