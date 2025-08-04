import java.util.Scanner;

public class Calculator {

    // Addition Method
    public static double addition(double a, double b) {
        return a + b;
    }

    // Subtraction Method
    public static double Subtraction(double a, double b) {
        return a - b;
    }

    // Multiplication Method
    public static double multiplication(double a, double b) {
        return a * b;
    }

    // Division Method 
    public static double division(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalc = true;

        System.out.println("=== Simple Java Console Calculator ===");

        while (continueCalc) {
            System.out.print("\nEnter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            System.out.println("Choose operation:");
            System.out.println("1. Add (+)");
            System.out.println("2. Subtract (-)");
            System.out.println("3. Multiply (*)");
            System.out.println("4. Divide (/)");
            System.out.print("Enter your choice (1-4): ");
            int choice = scanner.nextInt();

            double result = 0;

            switch (choice) {
                case 1:
                    result = addition(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 2:
                    result = Subtraction(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 3:
                    result = multiplication(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 4:
                    result = division(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            String cont = scanner.next();

            if (!cont.equalsIgnoreCase("yes")) {
                continueCalc = false;
                System.out.println("Thank you for using the calculator. Goodbye!");
            }
        }

        scanner.close();
    }
}