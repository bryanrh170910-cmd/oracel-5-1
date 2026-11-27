package soal1;

import java.util.Scanner;

/**
 * Driver class untuk menguji TernaryChecker dengan input pengguna.
 */
public class TernaryDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nilai bilangan bulat x: ");
        int inputX = scanner.nextInt();

        TernaryChecker checker = new TernaryChecker(inputX);
        boolean hasil = checker.isLessThanOrEqualToSeven();

        System.out.println("Apakah x <= 7? " + hasil);

        scanner.close();
    }
}
