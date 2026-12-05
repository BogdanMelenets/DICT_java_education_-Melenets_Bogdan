package TicTacToe;

import java.util.Scanner;

public class TicTacToe {

    record stroka_pole(String granitsa1, String stan1, String stan2, String stan3, String granitsa2) {
        public void print() {
            System.out.println(granitsa1 + stan1 + stan2 + stan3 + granitsa2);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter cells:");
        String input = scanner.nextLine();

        // Перевірка на довжину (9) та дозволені символи (X, латинська O, кирилична О, _)
        if (!input.matches("[XOО_]{9}")) {
            System.out.println("Error: you must enter exactly 9 characters (only X, O, or _).");
            return;
        }

        // Оголошення та ініціалізація масиву
        stroka_pole[] board = {
                new stroka_pole("_", "_", "_", "_", "_"),
                new stroka_pole("|", String.valueOf(input.charAt(0)), String.valueOf(input.charAt(1)), String.valueOf(input.charAt(2)), "|"),
                new stroka_pole("|", String.valueOf(input.charAt(3)), String.valueOf(input.charAt(4)), String.valueOf(input.charAt(5)), "|"),
                new stroka_pole("|", String.valueOf(input.charAt(6)), String.valueOf(input.charAt(7)), String.valueOf(input.charAt(8)), "|"),
                new stroka_pole("_", "_", "_", "_", "_"),
        };

        // Виведення кожного рядка масиву
        for (stroka_pole row : board) {
            row.print();
        }

        // Виклик методу перевірки перемоги
        peremoga(board);
    }

    public static void peremoga(stroka_pole[] pole) {
        // Перевірка 3 горизонтальних рядків (індекси 1, 2, 3)
        for (int i = 1; i <= 3; i++) {
            if (!pole[i].stan1().equals("_") &&
                    pole[i].stan1().equals(pole[i].stan2()) &&
                    pole[i].stan2().equals(pole[i].stan3())) {
                System.out.println(pole[i].stan1() + " wins");
                return;
            }
        }

        // Перевірка 3 вертикальних стовпців
        if (!pole[1].stan1().equals("_") && pole[1].stan1().equals(pole[2].stan1()) && pole[2].stan1().equals(pole[3].stan1())) {
            System.out.println(pole[1].stan1() + " wins");
            return;
        }
        if (!pole[1].stan2().equals("_") && pole[1].stan2().equals(pole[2].stan2()) && pole[2].stan2().equals(pole[3].stan2())) {
            System.out.println(pole[1].stan2() + " wins");
            return;
        }
        if (!pole[1].stan3().equals("_") && pole[1].stan3().equals(pole[2].stan3()) && pole[2].stan3().equals(pole[3].stan3())) {
            System.out.println(pole[1].stan3() + " wins");
            return;
        }

        // Перевірка 2 діагоналей
        if (!pole[1].stan1().equals("_") && pole[1].stan1().equals(pole[2].stan2()) && pole[2].stan2().equals(pole[3].stan3())) {
            System.out.println(pole[1].stan1() + " wins");
            return;
        }
        if (!pole[1].stan3().equals("_") && pole[1].stan3().equals(pole[2].stan2()) && pole[2].stan2().equals(pole[3].stan1())) {
            System.out.println(pole[1].stan3() + " wins");
            return;
        }
    }
}