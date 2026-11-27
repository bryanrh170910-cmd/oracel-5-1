package soal2;

import java.util.Scanner;

/**
 * Driver class untuk menjalankan program kalkulator menggunakan Scanner.
 */
public class CalculatorDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama (double): ");
        double num1 = scanner.nextDouble();

        System.out.print("Masukkan bilangan kedua (double): ");
        double num2 = scanner.nextDouble();

        System.out.print("Masukkan operator (*, +, /, %, -): ");
        char op = scanner.next().charAt(0);

        Calculator calculator = new Calculator(num1, num2, op);

        try {
            // Menampilkan hasil dari logika switch
            double switchResult = calculator.calculateWithSwitch();
            System.out.println("Hasil (menggunakan switch)  : " + switchResult);

            // Menampilkan hasil dari logika if/else
            double ifElseResult = calculator.calculateWithIfElse();
            System.out.println("Hasil (menggunakan if/else) : " + ifElseResult);
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}
