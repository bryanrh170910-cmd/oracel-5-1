package soal2;

/**
 * Object class yang merepresentasikan kalkulator sederhana
 * dengan dua implementasi logika: switch dan if/else.
 */
public class Calculator {
    private double firstNumber;
    private double secondNumber;
    private char operator;

    public Calculator() {
        this.firstNumber = 0.0;
        this.secondNumber = 0.0;
        this.operator = '+';
    }

    public Calculator(double firstNumber, double secondNumber, char operator) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
        this.operator = operator;
    }

    public double getFirstNumber() {
        return firstNumber;
    }

    public void setFirstNumber(double firstNumber) {
        this.firstNumber = firstNumber;
    }

    public double getSecondNumber() {
        return secondNumber;
    }

    public void setSecondNumber(double secondNumber) {
        this.secondNumber = secondNumber;
    }

    public char getOperator() {
        return operator;
    }

    public void setOperator(char operator) {
        this.operator = operator;
    }

    // Menghitung hasil menggunakan pernyataan switch
    public double calculateWithSwitch() {
        double result;
        switch (operator) {
            case '+':
                result = firstNumber + secondNumber;
                break;
            case '-':
                result = firstNumber - secondNumber;
                break;
            case '*':
                result = firstNumber * secondNumber;
                break;
            case '/':
                if (secondNumber == 0) {
                    throw new ArithmeticException("Pembagian dengan nol tidak diperbolehkan.");
                }
                result = firstNumber / secondNumber;
                break;
            case '%':
                if (secondNumber == 0) {
                    throw new ArithmeticException("Modulus dengan nol tidak diperbolehkan.");
                }
                result = firstNumber % secondNumber;
                break;
            default:
                throw new IllegalArgumentException("Operator tidak valid: " + operator);
        }
        return result;
    }

    // Menghitung hasil menggunakan pernyataan if/else
    public double calculateWithIfElse() {
        double result;
        if (operator == '+') {
            result = firstNumber + secondNumber;
        } else if (operator == '-') {
            result = firstNumber - secondNumber;
        } else if (operator == '*') {
            result = firstNumber * secondNumber;
        } else if (operator == '/') {
            if (secondNumber == 0) {
                throw new ArithmeticException("Pembagian dengan nol tidak diperbolehkan.");
            }
            result = firstNumber / secondNumber;
        } else if (operator == '%') {
            if (secondNumber == 0) {
                throw new ArithmeticException("Modulus dengan nol tidak diperbolehkan.");
            }
            result = firstNumber % secondNumber;
        } else {
            throw new IllegalArgumentException("Operator tidak valid: " + operator);
        }
        return result;
    }
}
