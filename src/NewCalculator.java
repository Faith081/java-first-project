import java.util.Scanner;

public class NewCalculator {

    private static final Scanner SCANNER = new Scanner(System.in);

    public void start() {
        double firstNumber;
        double secondNumber;
        char operator;
        double result = 0;

        System.out.print("Enter the first Number : ");
        firstNumber = SCANNER.nextDouble();

        System.out.print("Enter the operator(+, -, *, /, ^) :");
        operator = SCANNER.next().charAt(0);

        System.out.print("Enter the second Number: ");
        secondNumber = SCANNER.nextDouble();

        switch (operator) {
            case '+' -> result = firstNumber + secondNumber;
            case '-' -> result = firstNumber - secondNumber;
            case '*' -> result = firstNumber * secondNumber;
            case '^' -> result = Math.pow(firstNumber, secondNumber);
            case '/' -> {
                if (secondNumber == 0) {
                    System.out.println("cannot be divided by zero!");
                } else {
                    result = firstNumber / secondNumber;
                }
            }
            default -> System.out.println(operator + "not an operator");

        }

        System.out.println(result);
    }

    public void stop() {
        SCANNER.close();
        System.out.println("Calculator Application has been stopped.");
    }

    public boolean askUserToContinue() {
        System.out.print("Do you want to continue (y/n): ");
        String response = SCANNER.next().trim();
        return response.equalsIgnoreCase("y");
    }
}
