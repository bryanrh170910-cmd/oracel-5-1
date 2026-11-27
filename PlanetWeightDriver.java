package soal4;

import java.util.Scanner;

/**
 * Driver class untuk menampilkan menu planet dan mencetak hasil konversi berat.
 */
public class PlanetWeightDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your weight on Earth (in lbs): ");
        double weight = scanner.nextDouble();

        System.out.println("Select a planet from the menu below:");
        System.out.println("1. Merkurius");
        System.out.println("2. Venus");
        System.out.println("3. Mars");
        System.out.println("4. Jupiter");
        System.out.println("5. Saturnus");
        System.out.println("6. Uranus");
        System.out.println("7. Neptunus");
        System.out.print("Enter your choice (1-7): ");
        int choice = scanner.nextInt();

        PlanetWeight planetWeight = new PlanetWeight(weight, choice);
        String planetName = planetWeight.getPlanetName();

        if (planetName != null) {
            double convertedWeight = planetWeight.calculateWeightOnPlanet();
            System.out.printf("Your weight on %s is %.2f lbs.%n", planetName, convertedWeight);
        } else {
            System.out.println("Invalid planet selection. Please choose a number between 1 and 7.");
        }

        scanner.close();
    }
}
