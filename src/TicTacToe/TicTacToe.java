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
        String coord;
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

        Boolean OkCoord=false;
        do {
            System.out.print("Enter the coordinates:");
            coord = scanner.nextLine();
            if (!coord.matches("[1-9] [1-9]")) { System.out.println("Error! Enter two digits separated by a space!");}
            else if (!coord.matches("[123 ]{3}")) { System.out.println("Coordinates should be from 1 to 3!");}
               else if (!yacheyka(board, Character.getNumericValue(coord.charAt(0)), Character.getNumericValue(coord.charAt(2))).equals("_"))
                  {System.out.println("This cell is occupied! Choose another one!");}
                else OkCoord=true;
        }
        while (!OkCoord);

        int x = Character.getNumericValue(coord.charAt(0));
        int y = Character.getNumericValue(coord.charAt(2));

        if (y == 1) {
            board[x] = new stroka_pole("|", "X", board[x].stan2(), board[x].stan3(), "|");
        } else if (y == 2) {
            board[x] = new stroka_pole("|", board[x].stan1(), "X", board[x].stan3(), "|");
        } else if (y == 3) {
            board[x] = new stroka_pole("|", board[x].stan1(), board[x].stan2(), "X", "|");
        }

        // Виведення кожного рядка масиву
        for (stroka_pole row : board) {
            row.print();
        }

        // Виклик методу перевірки перемоги
        String result = peremoga(board);
        switch (result) {
            case "X" -> System.out.println("X wins");
            case "O" -> System.out.println("O wins");
            case "D" -> System.out.println("Draw");
            case "G" -> System.out.println("Game not finished");
            case "I" -> System.out.println("Impossible");
        }
    }



    public static String peremoga(stroka_pole[] pole) {
        // 0. Підрахунок символів та перевірка різниці ходів
        int cX = 0, cO = 0, cP = 0;
        for (int i = 1; i <= 3; i++) {
            String[] cells = { pole[i].stan1(), pole[i].stan2(), pole[i].stan3() };
            for (String cell : cells) {
                if (cell.equals("X")) cX++;
                else if (cell.equals("O")) cO++;
                else if (cell.equals("_")) cP++;
            }
        }

        if (Math.abs(cX - cO) > 1) {
            return "I";
        }

        boolean winX = false;
        boolean winO = false;

        // 1. Перевірка 3 горизонтальних рядків
        for (int i = 1; i <= 3; i++) {
            if (!pole[i].stan1().equals("_") &&
                    pole[i].stan1().equals(pole[i].stan2()) &&
                    pole[i].stan2().equals(pole[i].stan3())) {
                if (pole[i].stan1().equals("X")) winX = true;
                else winO = true;
            }
        }

        // 2. Перевірка 3 вертикальних стовпців
        if (!pole[1].stan1().equals("_") && pole[1].stan1().equals(pole[2].stan1()) && pole[2].stan1().equals(pole[3].stan1())) {
            if (pole[1].stan1().equals("X")) winX = true;
            else winO = true;
        }
        if (!pole[1].stan2().equals("_") && pole[1].stan2().equals(pole[2].stan2()) && pole[2].stan2().equals(pole[3].stan2())) {
            if (pole[1].stan2().equals("X")) winX = true;
            else winO = true;
        }
        if (!pole[1].stan3().equals("_") && pole[1].stan3().equals(pole[2].stan3()) && pole[2].stan3().equals(pole[3].stan3())) {
            if (pole[1].stan3().equals("X")) winX = true;
            else winO = true;
        }

        // 3. Перевірка 2 діагоналей
        if (!pole[2].stan2().equals("_") && (
                (pole[1].stan1().equals(pole[2].stan2()) && pole[2].stan2().equals(pole[3].stan3())) ||
                        (pole[1].stan3().equals(pole[2].stan2()) && pole[2].stan2().equals(pole[3].stan1()))
        )) {
            if (pole[2].stan2().equals("X")) winX = true;
            else winO = true;
        }

        // 4. Підсумoк
        if (winX && winO) return "I"; // Виграли обидва — неможливо
        if (winX) return "X";
        if (winO) return "O";
        if (cP == 0) return "D";      // Нічия (немає порожніх клітинок)
        return "G";                   // Гра не закінчена (є порожні клітинки)
    }

    public static String yacheyka(stroka_pole[] pole, int x, int y) {
        if (y == 1) return pole[x].stan1();
        if (y == 2) return pole[x].stan2();
        if (y == 3) return pole[x].stan3();
        return "Impossible";
    }
}