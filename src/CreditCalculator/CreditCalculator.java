package CreditCalculator;

public class CreditCalculator {
    public static void main(String[] args) {
        String type = System.getProperty("type");
        String principalStr = System.getProperty("principal");
        String paymentStr = System.getProperty("payment");
        String periodsStr = System.getProperty("periods");
        String interestStr = System.getProperty("interest");

        Double principal = null;
        Double payment = null;
        Integer periods = null;
        Double interest = null;

        int paramCount = 0;
        if (type != null) paramCount++;

        try {
            if (principalStr != null) {
                principal = Double.parseDouble(principalStr);
                paramCount++;
            }
            if (paymentStr != null) {
                payment = Double.parseDouble(paymentStr);
                paramCount++;
            }
            if (periodsStr != null) {
                periods = Integer.parseInt(periodsStr);
                paramCount++;
            }
            if (interestStr != null) {
                interest = Double.parseDouble(interestStr);
                paramCount++;
            }
        } catch (NumberFormatException e) {
            System.out.println("Incorrect parameters");
            return;
        }

        if (type == null || (!type.equals("annuity") && !type.equals("diff"))) {
            System.out.println("Incorrect parameters");
            return;
        }
        if (interest == null || interest < 0) {
            System.out.println("Incorrect parameters");
            return;
        }
        if (paramCount < 4 ||
                (principal != null && principal < 0) ||
                (payment != null && payment < 0) ||
                (periods != null && periods < 0)) {
            System.out.println("Incorrect parameters");
            return;
        }

        double i = interest / (12 * 100);

        if (type.equals("diff")) {
            if (payment != null || principal == null || periods == null) {
                System.out.println("Incorrect parameters");
                return;
            }

            int totalPaid = 0;
            for (int m = 1; m <= periods; m++) {
                double dm = (principal / periods) + i * (principal - (principal * (m - 1)) / periods);
                int monthlyPayment = (int) Math.ceil(dm);
                totalPaid += monthlyPayment;
                System.out.println("Month " + m + ": payment is " + monthlyPayment);
            }
            int overpayment = (int) (totalPaid - principal);
            System.out.println("\nOverpayment = " + overpayment);

        } else {
            if (payment == null && principal != null && periods != null) {
                double annuityPayment = principal * ((i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1));
                int monthlyPayment = (int) Math.ceil(annuityPayment);
                int overpayment = (int) (monthlyPayment * periods - principal);

                System.out.println("Your annuity payment = " + monthlyPayment + "!");
                System.out.println("Overpayment = " + overpayment);

            } else if (principal == null && payment != null && periods != null) {
                double calcPrincipal = payment / ((i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1));
                int loanPrincipal = (int) Math.floor(calcPrincipal);
                int overpayment = (int) (payment * periods - loanPrincipal);

                System.out.println("Your loan principal = " + loanPrincipal + "!");
                System.out.println("Overpayment = " + overpayment);

            } else if (periods == null && principal != null && payment != null) {
                int n = (int) Math.ceil(Math.log(payment / (payment - i * principal)) / Math.log(1 + i));
                int years = n / 12;
                int months = n % 12;

                StringBuilder result = new StringBuilder("It will take ");
                if (years > 0) {
                    result.append(years).append(years == 1 ? " year" : " years");
                }
                if (years > 0 && months > 0) {
                    result.append(" and ");
                }
                if (months > 0) {
                    result.append(months).append(months == 1 ? " month" : " months");
                }
                result.append(" to repay this loan!");

                int overpayment = (int) (payment * n - principal);
                System.out.println(result);
                System.out.println("Overpayment = " + overpayment);

            } else {
                System.out.println("Incorrect parameters");
            }
        }
    }
}
