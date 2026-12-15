package RockPaperScissors;
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] options = {"rock", "paper", "scissors"};

        // Зчитуємо вибір користувача
        String userChoice = scanner.next();

        // Випадковий вибір комп'ютера
        String computerChoice = options[random.nextInt(options.length)];

        // Порівнюємо результати та виводимо підсумок
        if (userChoice.equals(computerChoice)) {
            System.out.println("There is a draw (" + computerChoice + ")");
        } else if (
                ("rock".equals(userChoice) && "scissors".equals(computerChoice)) ||
                        ("paper".equals(userChoice) && "rock".equals(computerChoice)) ||
                        ("scissors".equals(userChoice) && "paper".equals(computerChoice))
        ) {
            System.out.println("Well done. The computer chose " + computerChoice + " and failed");
        } else {
            System.out.println("Sorry, but the computer chose " + computerChoice);
        }
    }
}

