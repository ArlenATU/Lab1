package ie.atu.week1;
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner scan1 = new Scanner(System.in);

        System.out.print("Choose an operation (add, subtract, multiply, divide): ");
        String operation = scan1.next();

        System.out.println("Please enter a number: ");
        double firstNum = scan1.nextDouble();
        System.out.println("you entered " + firstNum);


        System.out.println("Please enter a second number:" );
        double secondNum = scan1.nextDouble();
        System.out.println("You entered " + secondNum);

        boolean validOperation = true;
        double result = switch (operation) {
            case "add" -> {
                yield firstNum + secondNum;
            }
            case "subtract" -> {
                yield firstNum - secondNum;
            }
            case "multiply" -> {
                yield firstNum * secondNum;
            }
            case "divide" -> {
                yield firstNum / secondNum;
            }
            default -> {
                System.out.println("Invalid operation '" + operation +"'");
                validOperation = false;
                yield 0;
            }
        };
        if(validOperation){
            System.out.println("The result is: " + result);
        }

    }
}
