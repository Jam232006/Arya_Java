import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double num1, num2, result = 0;
        char operator;

        System.out.println("Enter first number:");
        num1 = sc.nextDouble();

        System.out.println("Enter second number:");
        num2 = sc.nextDouble();

        System.out.println("Enter operator (+, -, *, /):");
        operator = sc.next().charAt(0);

        switch (operator) {

            case '+':
                result = num1 + num2;
                System.out.println("Result: " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Result: " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Result: " + result);
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;

            default:
                System.out.println("Invalid Operator!");
        }

        sc.close();
    }
}
