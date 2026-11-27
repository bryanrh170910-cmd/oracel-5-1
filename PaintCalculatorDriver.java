package soal7;

import java.util.Scanner;

/**
 * Driver class untuk membaca dimensi ruangan dan menampilkan kebutuhan kaleng cat optimal.
 */
public class PaintCalculatorDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan tinggi ruangan (kaki): ");
        double height = scanner.nextDouble();

        System.out.print("Masukkan panjang ruangan (kaki): ");
        double length = scanner.nextDouble();

        System.out.print("Masukkan lebar ruangan (kaki): ");
        double width = scanner.nextDouble();

        PaintCalculator calculator = new PaintCalculator(length, width, height);

        double totalArea = calculator.calculateTotalPaintArea();
        int fiveLiterCans = calculator.getOptimalFiveLiterCans();
        int oneLiterCans = calculator.getOptimalOneLiterCans();
        int totalCost = calculator.calculateTotalCost();

        System.out.printf("Total luas area yang dicat : %.2f kaki persegi%n", totalArea);
        System.out.println("Jumlah kaleng optimal yang harus dibeli:");
        System.out.println("- Ember 5 liter ($15) : " + fiveLiterCans + " kaleng");
        System.out.println("- Ember 1 liter ($4)  : " + oneLiterCans + " kaleng");
        System.out.println("Total biaya           : $" + totalCost);

        scanner.close();
    }
}
