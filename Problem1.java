import java.util.Scanner;

class Calculator {

    double a;
    double b;
    String operation;

    Calculator(double a, double b, String operation) {
        this.a = a;
        this.b = b;
        this.operation = operation;
    }

    void calculate() {
        switch (operation.toLowerCase()) {
            case "add":
            case "+":
                System.out.println("Result: " + (a + b));
                break;

            case "subtract":
            case "-":
                System.out.println("Result: " + (a - b));
                break;

            case "multiply":
            case "*":
                System.out.println("Result: " + (a * b));
                break;

            case "divide":
            case "/":
                if (b != 0) {
                    System.out.println("Result: " + (a / b));
                } else {
                    System.out.println("Error: Division by zero is not allowed");
                }
                break;

            default:
                System.out.println("Invalid operation");
        }
    }
}

public class Problem1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (add, subtract, multiply, divide): ");
        String operation = sc.next();

        Calculator calc = new Calculator(a, b, operation);
        calc.calculate();

        sc.close();
    }
}
