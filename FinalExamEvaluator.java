package soal6;

/**
 * Object class untuk menentukan kelayakan pembebasan ujian akhir mahasiswa
 * menggunakan satu pernyataan kondisi if.
 */
public class FinalExamEvaluator {
    private double average;
    private int daysAbsent;

    public FinalExamEvaluator() {
        this.average = 0.0;
        this.daysAbsent = 0;
    }

    public FinalExamEvaluator(double average, int daysAbsent) {
        this.average = average;
        this.daysAbsent = daysAbsent;
    }

    public double getAverage() {
        return average;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    public int getDaysAbsent() {
        return daysAbsent;
    }

    public void setDaysAbsent(int daysAbsent) {
        this.daysAbsent = daysAbsent;
    }

    // Menggunakan satu pernyataan if gabungan sesuai instruksi soal
    public boolean isExempt() {
        boolean exempt = false;
        if ((average >= 90 && daysAbsent <= 3) || (average >= 80 && daysAbsent == 0)) {
            exempt = true;
        }
        return exempt;
    }
}
