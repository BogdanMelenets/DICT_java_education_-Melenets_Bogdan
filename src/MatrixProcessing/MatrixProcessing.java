package MatrixProcessing;

import java.util.Scanner;
import java.util.Arrays;

public class MatrixProcessing {
    private int stroka1;
    private int stolb1;
    private double[][] data1;

    private int stroka2;
    private int stolb2;
    private double[][] data2;

    private int strokaRes;
    private int stolbRes;
    private double [][] dataRes;

    private String diya;
    private int constanta;
    private String errorMsg = "";

    // Конструктор для операцій з двома матрицями (наприклад, SUM)
    public MatrixProcessing(int stroka1, int stolb1, double[][] data1,
                            int stroka2, int stolb2, double [][] data2,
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
        this.dataRes = new double [this.strokaRes][this.stolbRes];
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

    // Функція сума матриць
    public static double[][] summatrix (double[][] matrix1, double[][] matrix2) {
        int rows1 = matrix1.length;
        int cols1 = matrix1[0].length;

        int rows2 = matrix2.length;
        int cols2 = matrix2[0].length;

        // Перевірка, чи збігаються розміри матриць
        if (rows1 != rows2 || cols1 != cols2) {
            throw new IllegalArgumentException("The operation cannot be performed.");
        }

        double[][] result = new double[rows1][cols1];

        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols1; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }

        return result;
    }

    // Виконання операції над матрицями
 /*   public int[][] multiplMatrix() {
        if ("ERROR".equals(checkError())) {
            throw new IllegalArgumentException("ERROR");
        }

        if ("SUM".equals(this.diya)) {
            for (int i = 0; i < this.stroka1; i++) {
                for (int j = 0; j < this.stolb1; j++) {
                    this.dataRes[i][j] = this.data1[i][j] + this.data2[i][j];
                }
            }
        }
        return this.dataRes;
    }
*/
    // Допоміжний клас для зручного повернення розмірів і даних при зчитуванні
    static class MatrixData {
        int stroka;
        int stolb;
        double [][] data;

        MatrixData(int stroka, int stolb, double [][] data) {
            this.stroka = stroka;
            this.stolb = stolb;
            this.data = data;
        }
    }

    // Метод для зчитування матриці з консолі
    public static MatrixData readMatrix(Scanner scanner) {
        //Зчитуємо розмір матриці
        System.out.print("Enter size of matrix: >");
        String sizem=scanner.nextLine();
        //переводимо строку у числовий масив з роздільником пробіл
        double[] numbers = Arrays.stream(sizem.trim().split("\\s+"))
                .mapToDouble(Double::parseDouble) // <-- Велика літера D у слові Double
                .toArray();
        int stroka = (int) numbers[0];
        int stolb = (int) numbers[1];
        //створюємо матрицю
        double [][] data = new double[stroka][stolb];
        String work1="";
        System.out.println("Enter matrix:");
        for (int i = 0; i < stroka; i++) {
            //зчитуємо і строку
             work1 = scanner.nextLine();
             //перетворюємо зчитану строку на числовий масив з роздільноком пробіл
            double[] numbers1 = Arrays.stream(work1.trim().split("\\s+"))
                    .mapToDouble(Double::parseDouble)
                    .toArray();
            //переносимо числовий масив у строку матриці
            for (int j = 0; j < stolb; j++) {
                data[i][j] = numbers1[j];}
            }

        return new MatrixData(stroka, stolb, data);
    }

    // Метод для виводу матриці в консоль
    public static void printMatrix(double [][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                double val = matrix[i][j];

                // Перевіряємо, чи має число дробову частину
                if (val == (long) val) {
                    System.out.print((long) val);
                } else {
                    System.out.print(val);
                }

                // Додаємо пробіл між елементами, але не в самому кінці рядка
                if (j < matrix[i].length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println(); // Перехід на новий рядок матриці
        }
    }
    // Функція множення матриці на число
    public static double [][] multiplyByConst(double [][] matrix, double constanta) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double [][] result = new double [rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix[i][j] * constanta;
            }
        }
        return result;
    }

    // Функція множення матриці на матрицю
    public static double [][] multiplyMatrices(double [][] matrix1, double [][] matrix2) {
        int rows1 = matrix1.length;
        int cols1 = matrix1[0].length;
        int rows2 = matrix2.length;
        int cols2 = matrix2[0].length;

        if (cols1 != rows2) {
            throw new IllegalArgumentException("ERROR");
        }

        double [][] result = new double [rows1][cols2];

        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols2; j++) {
                for (int k = 0; k < cols1; k++) {
                    result[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        return result;
    }

    // Функція транспонування
    public static double[][] transposeMatrix(double[][] matrix, String diya) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] result;

        switch (diya) {
            case "TRANS_G": // 1. Головна діагональ (Main diagonal)
                result = new double[cols][rows];
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        result[j][i] = matrix[i][j];
                    }
                }
                return result;

            case "TRANS_P": // 2. Побічна діагональ (Side diagonal)
                result = new double[cols][rows];
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        result[cols - j - 1][rows - i - 1] = matrix[i][j];
                    }
                }
                return result;

            case "TRANS_LG": // 3. Вертикальна лінія (Vertical line)
                result = new double[rows][cols];
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        result[i][j] = matrix[i][cols - 1 - j];
                    }
                }
                return result;

            case "TRANS_GG": // 4. Горизонтальна лінія (Horizontal line)
                result = new double[rows][cols];
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        result[i][j] = matrix[rows - 1 - i][j];
                    }
                }
                return result;

            default:
                throw new IllegalArgumentException("ERROR");
        }
    }

    //Функція визначення визначника
    public static double determinant(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // Визначник існує лише для квадратних матриць
        if (rows != cols) {
            throw new IllegalArgumentException("ERROR");
        }

        int n = rows;
        // Робимо копію матриці, щоб не змінювати вхідний масив
        double[][] temp = new double[n][n];
        for (int i = 0; i < n; i++) {
            temp[i] = matrix[i].clone();
        }

        double det = 1.0;

        for (int k = 0; k < n; k++) {
            // Якщо елемент на головній діагоналі дорівнює 0, шукаємо рядок нижче для перестановки
            if (temp[k][k] == 0) {
                boolean swapped = false;
                for (int row = k + 1; row < n; row++) {
                    if (temp[row][k] != 0) {
                        double[] swapTemp = temp[k];
                        temp[k] = temp[row];
                        temp[row] = swapTemp;
                        det = -det; // При перестановці двох рядків знак визначника змінюється
                        swapped = true;
                        break;
                    }
                }
                // Якщо весь стовпець нижче складається з нулів, визначник дорівнює 0
                if (!swapped) {
                    return 0.0;
                }
            }

            // Зведення до верхньотрикутного вигляду (ваша логіка з виправленими індексами)
            for (int j = k + 1; j < n; j++) {
                double r = temp[j][k] / temp[k][k];
                for (int i = k; i < n; i++) {
                    temp[j][i] = temp[j][i] - temp[k][i] * r;
                }
            }
        }

        // Перемножуємо елементи головної діагоналі
        for (int i = 0; i < n; i++) {
            det *= temp[i][i];
        }

        // Уникаємо виводу "-0.0" у Java через особливості чисел з плаваючою комою
        return (det == 0.0) ? 0.0 : det;
    }

    // Функція знаходження зворотної матриці (метод Гаусса-Жордана)
    public static double[][] inverseMatrix(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // Зворотна матриця існує лише для квадратних матриць
        if (rows != cols) {
            throw new IllegalArgumentException("This matrix doesn't have an inverse.");
        }

        int n = rows;
        double[][] A = new double[n][n];
        double[][] B = new double[n][n];

        // Копіюємо вхідну матрицю в A та створюємо одиничну матрицю B
        for (int i = 0; i < n; i++) {
            A[i] = matrix[i].clone();
            B[i][i] = 1.0; // Інші елементи за замовчуванням вже 0.0 у Java
        }

        for (int k = 0; k < n; k++) {
            // Пошук максимального за модулем елемента в поточному стовпці (головний елемент)
            int p = k;
            double maxABS = Math.abs(A[k][k]);

            for (int i = k + 1; i < n; i++) {
                double curABS = Math.abs(A[i][k]);
                if (curABS > maxABS) {
                    maxABS = curABS;
                    p = i;
                }
            }

            // Якщо максимальний елемент близький до нуля — матриця вироджена (визначник = 0)
            if (maxABS < 1e-13) {
                throw new IllegalArgumentException("This matrix doesn't have an inverse.");
            }

            // Перестановка рядків k та p, якщо знайдено більший елемент
            if (p != k) {
                double[] tempA = A[k];
                A[k] = A[p];
                A[p] = tempA;

                double[] tempB = B[k];
                B[k] = B[p];
                B[p] = tempB;
            }

            // Нормалізація поточного рядка (ділимо на головний елемент)
            double pivot = A[k][k];
            for (int j = 0; j < n; j++) {
                A[k][j] /= pivot;
                B[k][j] /= pivot;
            }

            // Занулення всіх інших елементів у стовпці k
            for (int i = 0; i < n; i++) {
                if (i != k) {
                    double factor = A[i][k];
                    if (factor != 0.0) {
                        for (int j = 0; j < n; j++) {
                            A[i][j] -= factor * A[k][j];
                            B[i][j] -= factor * B[k][j];
                        }
                    }
                }
            }
        }

        return B;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MatrixData m1, m2;
        while (true) {
            System.out.println("1. Add matrices");
            System.out.println("2. Multiply matrix by a constant");
            System.out.println("3. Multiply matrices");
            System.out.println("4. Transpose matrix");
            System.out.println("5. Calculate a determinant");
            System.out.println("6. Inverse matrix");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    m1 = readMatrix(scanner);
                    m2 = readMatrix(scanner);



                    System.out.println("The result is:");
                    try {
                        double [][] result = summatrix(m1.data, m2.data);
                        printMatrix(result);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage()); // Виведе "ERROR"
                    }
                    break;
                case "2":
                    //Множення матриці на константу

                    m1 = readMatrix(scanner);
                    // Зчитуємо число, на яке множимо
                    System.out.print("Enter constant: >");
                    double constanta = Double.parseDouble(scanner.nextLine().trim());


                    System.out.println("The result is:");
                    try {
                        // Викликаємо функцію множення на константу
                        double [][] result = multiplyByConst(m1.data, constanta);
                        printMatrix(result);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage()); // Виведе "ERROR"
                    }

                    break;
                case "3":
                    //Множення матриць
                    m1 = readMatrix(scanner);
                    m2 = readMatrix(scanner);
                    System.out.println("The result is:");
                    try {
                        // Викликаємо функцію множення на константу
                        double [][] result = multiplyMatrices(m1.data, m2.data);
                        printMatrix(result);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage()); // Виведе "ERROR"
                    }
                    break;
                case "4":
                    System.out.println("1. Main diagonal");
                    System.out.println("2. Side diagonal");
                    System.out.println("3. Vertical line");
                    System.out.println("4. Horizontal line");
                    System.out.print("Your choice: ");
                    String transChoice = scanner.nextLine().trim();

                    String diya = "";
                    if ("1".equals(transChoice)) diya = "TRANS_G";
                    else if ("2".equals(transChoice)) diya = "TRANS_P";
                    else if ("3".equals(transChoice)) diya = "TRANS_LG";
                    else if ("4".equals(transChoice)) diya = "TRANS_GG";

                    m1 = readMatrix(scanner);

                    System.out.println("The result is:");
                    try {
                        double[][] result = transposeMatrix(m1.data, diya);
                        printMatrix(result);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "5":
                    m1 = readMatrix(scanner);
                    System.out.println("The result is:");
                    try {
                        double det = determinant(m1.data);
                        // Виводимо без ".0", якщо число ціле
                        if (det == (long) det) {
                            System.out.println((long) det);
                        } else {
                            System.out.println(det);
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "6":
                    m1 = readMatrix(scanner);
                    System.out.println("The result is:");
                    try {
                        double[][] result = inverseMatrix(m1.data);
                        printMatrix(result);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "0":
                    return; // Вихід із програми
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }

        }


    }

}
