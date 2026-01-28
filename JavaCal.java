import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display menu for the calculator
        System.out.println("Simple Calculator");
        System.out.println("-----------------");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Exit");
        
        while (true) {
            System.out.print("\nChoose an operation (1-5): ");
            int choice = scanner.nextInt();

            // Exit condition
            if (choice == 5) {
                System.out.println("Exiting the calculator. Goodbye!");
                break;
            }

            // Input validation for valid choices
            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice. Please select a valid option (1-5).");
                continue;
            }

            // Input two numbers
            System.out.print("Enter the first number: ");
            double num1 = scanner.nextDouble();
            System.out.print("Enter the second number: ");
            double num2 = scanner.nextDouble();

            // Perform the selected operation
            switch (choice) {
                case 1: // Addition
                    System.out.println("Result: " + (num1 + num2));
                    break;
                case 2: // Subtraction
                    System.out.println("Result: " + (num1 - num2));
                    break;
                case 3: // Multiplication
                    System.out.println("Result: " + (num1 * num2));
                    break;
                case 4: // Division
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed.");
                    } else {
                        System.out.println("Result: " + (num1 / num2));
                    }
                    break;
                default:
                    System.out.println("Invalid operation.");
            }
        }

        scanner.close(); // Close the scanner to prevent resource leaks
    }
}
