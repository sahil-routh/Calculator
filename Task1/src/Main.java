import java.util.*;
class calculator{
    public static double add(double a, double b){
        return a+b;
    }
    public static double sub(double a, double b){
        return a-b;
    }
    public static double multiply(double a, double b){
        return a*b;
    }
    public static double div(double a, double b){
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return Double.NaN;
        }
        return a/b;
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("--- Simple Calculator ---");
        int numberOfCalculations = 1;
        for (int i = 1; i <= numberOfCalculations; i++) {
            System.out.println("\nCalculation " + i + " of " + numberOfCalculations);
            System.out.print("Enter first number: ");
            double num1 = input.nextDouble();

            System.out.print("Enter operator (+, -, *, /): ");
            char operator = input.next().charAt(0);

            System.out.print("Enter second number: ");
            double num2 = input.nextDouble();

            double result;

            switch (operator) {
                case '+':
                    result = calculator.add(num1, num2);
                    break;
                case '-':
                    result = calculator.sub(num1, num2);
                    break;
                case '*':
                    result = calculator.multiply(num1, num2);
                    break;
                case '/':
                    result = calculator.div(num1, num2);
                    break;
                default:
                    System.out.println("Invalid operator.");
                    continue;
            }
            System.out.println("Result: "+result);

        }
        System.out.println("\nCalculator finished. Thanks for using it!");
    }
}