import java.util.Scanner;

// Types names should start with upper case
public class CalculatorApp {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args){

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
        SCANNER.close();

    }

}

