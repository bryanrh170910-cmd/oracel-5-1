package soal1;

/**
 * Object class untuk mengevaluasi nilai x menggunakan operator ternary.
 */
public class TernaryChecker {
    private int x;

    // Default constructor
    public TernaryChecker() {
        this.x = 0;
    }

    // Parameterized constructor
    public TernaryChecker(int x) {
        this.x = x;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    // Menggunakan operator ternary untuk mengembalikan true jika x <= 7
    public boolean isLessThanOrEqualToSeven() {
        return (x <= 7) ? true : false;
    }
}
