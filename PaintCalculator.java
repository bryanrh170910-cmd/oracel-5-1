package soal7;

/**
 * Object class untuk menghitung luas area pengecatan (4 dinding dan langit-langit)
 * serta menentukan jumlah kombinasi kaleng cat paling optimal dari segi biaya.
 */
public class PaintCalculator {
    private double length;
    private double width;
    private double height;

    // Konstanta spesifikasi kaleng cat
    private static final double FIVE_LITER_COVERAGE = 1500.0;
    private static final double ONE_LITER_COVERAGE = 300.0;
    private static final int FIVE_LITER_PRICE = 15;
    private static final int ONE_LITER_PRICE = 4;

    public PaintCalculator() {
        this.length = 0.0;
        this.width = 0.0;
        this.height = 0.0;
    }

    public PaintCalculator(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    // Menghitung luas total 4 dinding + langit-langit (lantai tidak dicat)
    public double calculateTotalPaintArea() {
        double wallArea = 2 * (length * height) + 2 * (width * height);
        double ceilingArea = length * width;
        return wallArea + ceilingArea;
    }

    // Menghitung jumlah optimal kaleng cat 5 liter
    public int getOptimalFiveLiterCans() {
        double totalArea = calculateTotalPaintArea();
        int fiveLiterCans = (int) (totalArea / FIVE_LITER_COVERAGE);
        double remainingArea = totalArea % FIVE_LITER_COVERAGE;

        // Jika sisa luas > 900 kaki persegi, 4 kaleng 1 liter ($16) lebih mahal
        // dibandingkan menambah 1 kaleng 5 liter ($15)
        if (remainingArea > 900.0) {
            fiveLiterCans++;
        }
        return fiveLiterCans;
    }

    // Menghitung jumlah optimal kaleng cat 1 liter
    public int getOptimalOneLiterCans() {
        double totalArea = calculateTotalPaintArea();
        double remainingArea = totalArea % FIVE_LITER_COVERAGE;

        if (remainingArea > 0 && remainingArea <= 900.0) {
            return (int) Math.ceil(remainingArea / ONE_LITER_COVERAGE);
        }
        return 0;
    }

    // Menghitung total biaya pembelian cat optimal
    public int calculateTotalCost() {
        return (getOptimalFiveLiterCans() * FIVE_LITER_PRICE)
             + (getOptimalOneLiterCans() * ONE_LITER_PRICE);
    }
}
