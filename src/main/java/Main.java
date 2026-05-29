import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Instantiate your core engine implementations
        matrixAddition adder = new matrixAddition();
        transsposition transposer = new transsposition();
        var multiplier = new multipplication();
        matrixAverage averager = new matrixAverage();

        System.out.println("=== Welcome to the Matrix Math Engine ===");

        while (true) {
            printMenu();
            int choice = getIntInput("Choose an option: ");

            if (choice == 5) {
                System.out.println("Exiting Matrix Math Engine. Goodbye!");
                break;
            }

            switch (choice) {
                case 1: // Matrix Addition
                    System.out.println("\n--- Matrix Addition ---");
                    int[][] a1 = inputMatrix("Matrix A");
                    int[][] b1 = inputMatrix("Matrix B");

                    // CLI Safeguard validation
                    if (a1.length != b1.length || a1[0].length != b1[0].length) {
                        System.out.println("Error: Matrices must have identical dimensions for addition!");
                        System.out.println("Matrix A: " + a1.length + "x" + a1[0].length);
                        System.out.println("Matrix B: " + b1.length + "x" + b1[0].length);
                    } else {
                        int[][] additionResult = adder.matrixAddition(a1, b1);
                        System.out.println("\nResult of Addition:");
                        printIntMatrix(additionResult);
                    }
                    break;

                case 2: // Transposition
                    System.out.println("\n--- Matrix Transposition ---");
                    int[][] tInput = inputMatrix("Matrix to Transpose");
                    int[][] transposeResult = transposer.transpose(tInput);
                    System.out.println("\nResult of Transposition:");
                    printIntMatrix(transposeResult);
                    break;

                case 3: // Matrix Multiplication
                    System.out.println("\n--- Matrix Multiplication ---");
                    int[][] a3 = inputMatrix("Matrix A");
                    int[][] b3 = inputMatrix("Matrix B");

                    // CLI Safeguard validation (Columns of A must equal Rows of B)
                    if (a3[0].length != b3.length) {
                        System.out.println("Error: Matrix multiplication illegal!");
                        System.out.println("Columns of Matrix A (" + a3[0].length + ") must match Rows of Matrix B (" + b3.length + ").");
                    } else {
                        int[][] multiplyResult = multiplier.multiply(a3, b3);
                        System.out.println("\nResult of Multiplication:");
                        printIntMatrix(multiplyResult);
                    }
                    break;

                case 4: // The Twist: Average & Scale to Double Array
                    System.out.println("\n--- The Twist: Average & Scale to Double ---");
                    int[][] scaleInput = inputMatrix("Target Matrix");

                    // Compute precise scalar double average using your class
                    double avg = averager.avg(scaleInput);
                    System.out.printf("Computed precise Matrix Average (double): %.4f\n", avg);

                    // Scale integer matrix cleanly into a multi-dimensional double array
                    double[][] doubleResult = scaleMatrixToDouble(scaleInput, avg);
                    System.out.println("\nResulting Precision Double Matrix:");
                    printDoubleMatrix(doubleResult);
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1 and 5.");
            }
        }
        scanner.close();
    }

    // --- Core Helper Method for the Twist (Primitive Type Promotion) ---
    private static double[][] scaleMatrixToDouble(int[][] matrix, double scalar) {
        double[][] doubleMatrix = new double[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                // Java promotes matrix[i][j] (int) to double automatically before multiplying
                doubleMatrix[i][j] = matrix[i][j] * scalar;
            }
        }
        return doubleMatrix;
    }

    // --- UI Layout and Input Helpers ---
    private static void printMenu() {
        System.out.println("\n=============================");
        System.out.println("1. Add Two Matrices");
        System.out.println("2. Transpose a Matrix");
        System.out.println("3. Multiply Two Matrices");
        System.out.println("4. Compute Average & Scale Matrix (The Twist)");
        System.out.println("5. Exit");
        System.out.println("=============================");
    }

    private static int[][] inputMatrix(String matrixName) {
        System.out.println("Configuring " + matrixName + ":");
        int rows = getIntInput("  Enter number of rows: ");
        int cols = getIntInput("  Enter number of columns: ");

        int[][] matrix = new int[rows][cols];
        System.out.println("  Enter elements row by row:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = getIntInput(String.format("    Element [%d][%d]: ", i, j));
            }
        }
        return matrix;
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.println("    Invalid input. Please enter an integer.");
                scanner.next(); // Clear invalid token
            }
        }
    }

    private static void printIntMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.print("  [ ");
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println("]");
        }
    }

    private static void printDoubleMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            System.out.print("  [ ");
            for (double val : row) {
                System.out.printf("%.4f ", val); // Format to 4 decimal places for clean layout
            }
            System.out.println("]");
        }
    }
}