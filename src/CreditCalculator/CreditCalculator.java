package CreditCalculator;
import java.util.Scanner;
import java.util.Set;

public class CreditCalculator {
        public static void main(String[] args) {
            double payment, periods, dmonths, lastpayment, principal, interest, i, annuityPayment;
            int months;
            Scanner scanner = new Scanner(System.in);
            System.out.println("What do you want to calculate?");
            System.out.println("type \"n\" for number of monthly payments,");
            System.out.println("type \"a\" for annuity monthly payment amount,");
            System.out.println("type \"p\" for loan principal:");
            String userInput = "";
            while (!userInput.equalsIgnoreCase("n") && !userInput.equalsIgnoreCase("a") && !userInput.equalsIgnoreCase("p")) {
                userInput = scanner.nextLine().trim();
                if (userInput.equalsIgnoreCase("n")) {
                    System.out.println("Enter the loan principal:");
                    principal = Double.parseDouble(scanner.nextLine());
                    System.out.println("Enter the monthly payment:");
                    payment = Double.parseDouble(scanner.nextLine());
                    System.out.println("Enter the loan interest:");
                    interest = Double.parseDouble(scanner.nextLine());
                    i=interest/(12*100);
                    double n = Math.ceil(Math.log(payment / (payment - i * principal)) / Math.log(1 + i));
                    double year=Math.floor(n/12);
                    dmonths=n-year*12;
                    System.out.println("It will take " + (int) year + " years and " + (int) dmonths + " months to repay this loan!");
                }
                if (userInput.equalsIgnoreCase("a")) {
                    System.out.println("Enter the loan principal:");
                    principal = Double.parseDouble(scanner.nextLine());
                    System.out.println("Enter the number of periods:");
                    periods= Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter the loan interest:");
                    interest = Double.parseDouble(scanner.nextLine());
                    i = interest / (12 * 100);
                    annuityPayment = principal * ((i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1));
                    int monthlyPayment = (int) Math.ceil(annuityPayment);
                    System.out.println("Your monthly payment = " + monthlyPayment + "!");

                }
                if (userInput.equalsIgnoreCase("p")) {
                    System.out.println("Enter the annuity payment:");
                    annuityPayment = Double.parseDouble(scanner.nextLine());
                    System.out.println("Enter the number of periods:");
                    periods= Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter the loan interest:");
                    interest = Double.parseDouble(scanner.nextLine());
                    i = interest / (12 * 100);
                    principal = annuityPayment / ((i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1));
                    int loanPrincipal = (int) Math.floor(principal);
                    System.out.println("Your loan principal = " + loanPrincipal + "!");
                }

                }
            scanner.close();
            }


        }


