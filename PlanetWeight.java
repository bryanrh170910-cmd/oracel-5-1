package soal4;

/**
 * Object class untuk menghitung berat badan pada planet lain di tata surya
 * berdasarkan faktor konversi gravitasi.
 */
public class PlanetWeight {
    private double earthWeight;
    private int planetChoice;

    public PlanetWeight() {
        this.earthWeight = 0.0;
        this.planetChoice = 1;
    }

    public PlanetWeight(double earthWeight, int planetChoice) {
        this.earthWeight = earthWeight;
        this.planetChoice = planetChoice;
    }

    public double getEarthWeight() {
        return earthWeight;
    }

    public void setEarthWeight(double earthWeight) {
        this.earthWeight = earthWeight;
    }

    public int getPlanetChoice() {
        return planetChoice;
    }

    public void setPlanetChoice(int planetChoice) {
        this.planetChoice = planetChoice;
    }

    // Mengembalikan nama planet sesuai nomor menu
    public String getPlanetName() {
        switch (planetChoice) {
            case 1:
                return "Mercury";
            case 2:
                return "Venus";
            case 3:
                return "Mars";
            case 4:
                return "Jupiter";
            case 5:
                return "Saturn";
            case 6:
                return "Uranus";
            case 7:
                return "Neptune";
            default:
                return null;
        }
    }

    // Menghitung berat di planet tujuan berdasarkan faktor konversi modul
    public double calculateWeightOnPlanet() {
        double conversionFactor;
        switch (planetChoice) {
            case 1: // Merkurius
                conversionFactor = 0.38;
                break;
            case 2: // Venus
                conversionFactor = 0.91;
                break;
            case 3: // Mars
                conversionFactor = 0.38;
                break;
            case 4: // Jupiter
                conversionFactor = 2.36;
                break;
            case 5: // Saturnus
                conversionFactor = 0.92;
                break;
            case 6: // Uranus
                conversionFactor = 0.89;
                break;
            case 7: // Neptunus
                conversionFactor = 1.13;
                break;
            default:
                throw new IllegalArgumentException("Pilihan planet tidak valid.");
        }
        return earthWeight * conversionFactor;
    }
}
