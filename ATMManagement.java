package ATM;
import java.util.Scanner;

public class ATMManagement {

	public static void main(String[] args) {



        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        double balance = 10000;
        int choice;

        System.out.println(" ATM MANAGEMENT SYSTEM ");

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == pin) {

            do {
                System.out.println("\n1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Change PIN");
                System.out.println("5. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Balance: " + balance);
                        break;

                    case 2:
                        System.out.print("Enter Amount: ");
                        double deposit = sc.nextDouble();

                        if (deposit > 0) {
                            balance += deposit;
                            System.out.println("Money Deposited Successfully!");
                        } else {
                            System.out.println("Invalid Amount!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Amount: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw > 0 && withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Please Collect Your Money.");
                        } else {
                            System.out.println("Insufficient Balance!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter New PIN: ");
                        pin = sc.nextInt();
                        System.out.println("PIN Changed Successfully!");
                        break;

                    case 5:
                        System.out.println("Thank You For Using ATM!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 5);

        } else {
            System.out.println("Incorrect PIN!");
        }

        sc.close();
    }


	}


