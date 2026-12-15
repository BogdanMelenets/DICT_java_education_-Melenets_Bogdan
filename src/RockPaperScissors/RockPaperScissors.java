package RockPaperScissors;

import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String userChoice = scanner.next();
        String computerChoice = "";

        if ("rock".equals(userChoice)) {
            computerChoice = "paper";
        } else if ("paper".equals(userChoice)) {
            computerChoice = "scissors";
        } else if ("scissors".equals(userChoice)) {
            computerChoice = "rock";
        }

        System.out.println("Sorry, but the computer chose " + computerChoice);
    }
}
