package CreditCalculator;
import java.util.Scanner;
import java.util.Set;

public class CreditCalculator {
        public static void main(String[] args) {
            double payment, periods, dmonths, lastpayment, principal;
            int months;

            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter the loan principal:");
            principal = scanner.nextDouble();
            System.out.println("What do you want to calculate?");
            System.out.println("type \"m\" – for number of monthly payments,");
            System.out.println("type \"p\" – for the monthly payment:");
            String userInput = "";
            while (!userInput.equalsIgnoreCase("m") && !userInput.equalsIgnoreCase("p")) {
                userInput = scanner.nextLine().trim();
                if (userInput.equalsIgnoreCase("m")) {
                    System.out.println("Enter the monthly payment:");
                    payment = Double.parseDouble(scanner.nextLine());
                    periods = principal / payment;
                    dmonths = Math.ceil(periods);
                    System.out.println("It will take " + (int) dmonths + " months to repay the loan");
                }
                if (userInput.equalsIgnoreCase("p")) {
                    System.out.println("Enter the number of months:");
                    months= Integer.parseInt(scanner.nextLine());
                    payment = Math.ceil(principal / months);
                    lastpayment = Math.floor(principal - (months - 1) * payment);
                    if (lastpayment != payment) {
                        System.out.println("Your monthly payment = " + (int) payment + " and the last payment =" + (int) lastpayment);
                                       }
                    else  {
                        System.out.println("Your monthly payment = " + (int) payment);
                    }
                }
            }

            scanner.close();
        }
    }

