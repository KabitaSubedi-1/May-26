import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Simple Calculator");

        System.out.print("Enter first number: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid first number.");
            scanner.close();
            return;
        }
        double num1 = scanner.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        String operatorInput = scanner.next();
        char operator = operatorInput.charAt(0);

        System.out.print("Enter second number: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid second number.");
            scanner.close();
            return;
        }
        double num2 = scanner.nextDouble();

        if (operator == '+') {
            System.out.println("Result: " + (num1 + num2));
        } else if (operator == '-') {
            System.out.println("Result: " + (num1 - num2));
        } else if (operator == '*') {
            System.out.println("Result: " + (num1 * num2));
        } else if (operator == '/') {
            if (num2 == 0) {
                System.out.println("Cannot divide by zero.");
            } else {
                System.out.println("Result: " + (num1 / num2));
            }
        } else {
            System.out.println("Invalid operator.");
        }

        scanner.close();
    }
}
