package scientificcalculator;
import java.util.Scanner;
public class calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        double num1, num2, result;

        do {

        	System.out.println("\nSCIENTIFIC CALCULATOR ");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square Root");
            System.out.println("6. Power");
            System.out.println("7. Sin");
            System.out.println("8. Cos");
            System.out.println("9. Tan");
            System.out.println("10. Log");
            System.out.println("11. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter two numbers: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    break;

                case 2:
                    System.out.print("Enter two numbers: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    break;

                case 3:
                    System.out.print("Enter two numbers: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    break;

                case 4:
                    System.out.print("Enter two numbers: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();

                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("Result: " + result);
                    } else {
                        System.out.println("Cannot divide by zero!");
                    }
                    break;

                case 5:
                    System.out.print("Enter number: ");
                    num1 = sc.nextDouble();

                    if (num1 >= 0) {
                        System.out.println("Square Root: " + Math.sqrt(num1));
                    } else {
                        System.out.println("Invalid number!");
                    }
                    break;

                case 6:
                    System.out.print("Enter base and power: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();
                    result = Math.pow(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case 7:
                    System.out.print("Enter angle: ");
                    num1 = sc.nextDouble();
                    result = Math.sin(Math.toRadians(num1));
                    System.out.println("Sin: " + result);
                    break;

                case 8:
                    System.out.print("Enter angle: ");
                    num1 = sc.nextDouble();
                    result = Math.cos(Math.toRadians(num1));
                    System.out.println("Cos: " + result);
                    break;

                case 9:
                    System.out.print("Enter angle: ");
                    num1 = sc.nextDouble();
                    result = Math.tan(Math.toRadians(num1));
                    System.out.println("Tan: " + result);
                    break;

                case 10:
                    System.out.print("Enter number: ");
                    num1 = sc.nextDouble();

                    if (num1 > 0) {
                        System.out.println("Log: " + Math.log10(num1));
                    } else {
                        System.out.println("Invalid number!");
                    }
                    break;

                case 11:
                    System.out.println("Calculator Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 11);

        sc.close();
    
	}

}
