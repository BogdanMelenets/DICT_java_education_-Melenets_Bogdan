package MatrixProcessing;

import java.util.Scanner;
import java.util.Arrays;

public class MatrixProcessing {
    private int stroka1;
    private int stolb1;
    private int[][] data1;

    private int stroka2;
    private int stolb2;
    private int[][] data2;

    private int strokaRes;
    private int stolbRes;
    private int[][] dataRes;

    private String diya;
    private int constanta;
    private String errorMsg = "";

    // Конструктор для операцій з двома матрицями (наприклад, SUM)
    public MatrixProcessing(int stroka1, int stolb1, int[][] data1,
                            int stroka2, int stolb2, int[][] data2,
                            String diya, int constanta) {
        this.stroka1 = stroka1;
        this.stolb1 = stolb1;
        this.data1 = data1;

        this.stroka2 = stroka2;
        this.stolb2 = stolb2;
        this.data2 = data2;

        this.diya = diya;
        this.constanta = constanta;

        this.strokaRes = stroka1;
        this.stolbRes = stolb1;
        this.dataRes = new int[this.strokaRes][this.stolbRes];
    }

    // Перевірка на помилки розмірності
    public String checkError() {
        if ("SUM".equals(this.diya)) {
            if (this.stroka1 != this.stroka2 || this.stolb1 != this.stolb2) {
                this.errorMsg = "ERROR";
            } else {
                this.errorMsg = "NOT ERROR";
            }
        } else if ("CONST".equals(this.diya)) {
            this.errorMsg = "NOT ERROR";
        }
        return this.errorMsg;
    }

    // Виконання операції над матрицями
    public int[][] multiplMatrix() {
        if ("ERROR".equals(checkError())) {
            throw new IllegalArgumentException("ERROR");
        }

        if ("SUM".equals(this.diya)) {
            for (int i = 0; i < this.stroka1; i++) {
                for (int j = 0; j < this.stolb1; j++) {
                    this.dataRes[i][j] = this.data1[i][j] + this.data2[i][j];
                }
            }
        } else if ("CONST".equals(this.diya)) {
            for (int i = 0; i < this.stroka1; i++) {
                for (int j = 0; j < this.stolb1; j++) {
                    this.dataRes[i][j] = this.data1[i][j] * this.constanta;
                }
            }
        }
        return this.dataRes;
    }

    // Допоміжний клас для зручного повернення розмірів і даних при зчитуванні
    static class MatrixData {
        int stroka;
        int stolb;
        int[][] data;

        MatrixData(int stroka, int stolb, int[][] data) {
            this.stroka = stroka;
            this.stolb = stolb;
            this.data = data;
        }
    }

    // Метод для зчитування матриці з консолі
    public static MatrixData readMatrix(Scanner scanner) {
        //Зчитуємо розмір матриці
        String sizem=scanner.nextLine();
        //переводимо строку у числовий масив з роздільником пробіл
        int[] numbers = Arrays.stream(sizem.trim().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();
        int stroka = numbers[0];
        int stolb = numbers[1];
        //створюємо матрицю
        int[][] data = new int[stroka][stolb];
        String work1="";

        for (int i = 0; i < stroka; i++) {
            //зчитуємо і строку
             work1 = scanner.nextLine();
             //перетворюємо зчитану строку на числовий масив з роздільноком пробіл
            int[] numbers1 = Arrays.stream(work1.trim().split("\\s+"))
                    .mapToInt(Integer::parseInt)
                    .toArray();
            //переносимо числовий масив у строку матриці
            for (int j = 0; j < stolb; j++) {
                data[i][j] = numbers1[j];}
            }

        return new MatrixData(stroka, stolb, data);
    }

    // Метод для красивого виводу матриці в консоль
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int j = 0; j < row.length; j++) {
                System.out.print(row[j] + (j < row.length - 1 ? " " : ""));
            }
            System.out.println();
        }
    }
    // Функція множення матриці на число
    public static int[][] multiplyByConst(int[][] matrix, int constanta) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix[i][j] * constanta;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       //Множення матриці на константу
        System.out.println("Вхід");
        MatrixData m1 = readMatrix(scanner);
        // Зчитуємо число, на яке множимо
        int constanta = Integer.parseInt(scanner.nextLine().trim());


        System.out.println("Вихід");
        try {
            // Викликаємо функцію множення на константу
            int[][] result = multiplyByConst(m1.data, constanta);
            printMatrix(result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Виведе "ERROR"
        }

        //Cума матриць
      /*
        MatrixData m2 = readMatrix(scanner);

        MatrixProcessing mult = new MatrixProcessing(
                m1.stroka, m1.stolb, m1.data,
                m2.stroka, m2.stolb, m2.data,
                "SUM", 1 );


        System.out.println("Вихід");
        try {
            int[][] result = mult.multiplMatrix();
            printMatrix(result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Виведе "ERROR"
        } */



        scanner.close();
    }
}
