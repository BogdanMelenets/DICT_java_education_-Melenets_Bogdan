package RockPaperScissors;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Виводимо запит імені без перенесення рядка (print замість println)
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine();
        System.out.println("Hello, " + userName);

        // Зчитуємо початковий рейтинг користувача з файлу rating.txt
        int rating = getInitialRating(userName, "rating.txt");

        String[] options = {"rock", "paper", "scissors"};

        while (true) {
            String userChoice = scanner.nextLine();

            if ("!exit".equals(userChoice)) {
                System.out.println("Bye!");
                break;
            }

            if ("!rating".equals(userChoice)) {
                System.out.println("Your rating: " + rating);
                continue;
            }

            if (!"rock".equals(userChoice) && !"paper".equals(userChoice) && !"scissors".equals(userChoice)) {
                System.out.println("Invalid input");
                continue;
            }

            String computerChoice = options[random.nextInt(options.length)];

            if (userChoice.equals(computerChoice)) {
                System.out.println("There is a draw (" + computerChoice + ")");
                rating += 50;
            } else if (
                    ("rock".equals(userChoice) && "scissors".equals(computerChoice)) ||
                            ("paper".equals(userChoice) && "rock".equals(computerChoice)) ||
                            ("scissors".equals(userChoice) && "paper".equals(computerChoice))
            ) {
                System.out.println("Well done. The computer chose " + computerChoice + " and failed");
                rating += 100;
            } else {
                System.out.println("Sorry, but the computer chose " + computerChoice);
            }
        }
    }

    private static int getInitialRating(String userName, String fileName) {
        File file = new File(fileName);
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(" ");
                if (parts.length == 2 && parts[0].equals(userName)) {
                    return Integer.parseInt(parts[1]);
                }
            }
        } catch (FileNotFoundException e) {
            // Якщо файл не знайдено, стартовий рейтинг залишається 0
        }
        return 0;
    }
}

