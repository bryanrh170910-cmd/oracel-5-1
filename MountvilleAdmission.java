package soal5;

/**
 * Object class untuk mengevaluasi kriteria penerimaan mahasiswa
 * di Mountville University.
 */
public class MountvilleAdmission {
    private boolean valedictorianOrSalutatorian;
    private int schoolSize;
    private double gpa;
    private int satScore;

    public MountvilleAdmission() {
        this.valedictorianOrSalutatorian = false;
        this.schoolSize = 0;
        this.gpa = 0.0;
        this.satScore = 0;
    }

    public MountvilleAdmission(boolean valedictorianOrSalutatorian, int schoolSize, double gpa, int satScore) {
        this.valedictorianOrSalutatorian = valedictorianOrSalutatorian;
        this.schoolSize = schoolSize;
        this.gpa = gpa;
        this.satScore = satScore;
    }

    public boolean isValedictorianOrSalutatorian() {
        return valedictorianOrSalutatorian;
    }

    public void setValedictorianOrSalutatorian(boolean valedictorianOrSalutatorian) {
        this.valedictorianOrSalutatorian = valedictorianOrSalutatorian;
    }

    public int getSchoolSize() {
        return schoolSize;
    }

    public void setSchoolSize(int schoolSize) {
        this.schoolSize = schoolSize;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public int getSatScore() {
        return satScore;
    }

    public void setSatScore(int satScore) {
        this.satScore = satScore;
    }

    // Memeriksa apakah pendaftar memenuhi salah satu dari empat syarat penerimaan
    public boolean isAccepted() {
        boolean condition1 = valedictorianOrSalutatorian && schoolSize >= 1400;
        boolean condition2 = gpa >= 4.0 && satScore >= 1100;
        boolean condition3 = gpa >= 3.5 && satScore >= 1300;
        boolean condition4 = gpa >= 3.0 && satScore >= 1500;

        return condition1 || condition2 || condition3 || condition4;
    }
}
