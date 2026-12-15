package RockPaperScissors;
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] options = {"rock", "paper", "scissors"};

        while (true) {
            String userChoice = scanner.nextLine();

            // Перевірка на вихід з програми
            if ("!exit".equals(userChoice)) {
                System.out.println("Bye!");
                break;
            }

            // Перевірка валідності введення
            if (!"rock".equals(userChoice) && !"paper".equals(userChoice) && !"scissors".equals(userChoice)) {
                System.out.println("Invalid input");
                continue;
            }

            // Випадковий вибір комп'ютера
            String computerChoice = options[random.nextInt(options.length)];

            // Визначення переможця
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
}

