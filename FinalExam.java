package soal6;

import java.util.Scanner;

/**
 * Driver class (FinalExam) untuk memeriksa pembebasan ujian akhir mahasiswa.
 */
public class FinalExam {
    public static void main(String[] args) {
        double average;
        int daysAbsent;
        Scanner reader = new Scanner(System.in);

        System.out.println("This program will determine if you can get out of the final exam.");
        System.out.println("Please answer the following questions.");

        System.out.println("What is your average in the class?");
        average = reader.nextDouble();

        System.out.println("How class lectures have you missed?");
        daysAbsent = reader.nextInt();

        FinalExamEvaluator evaluator = new FinalExamEvaluator(average, daysAbsent);

        if (evaluator.isExempt()) {
            System.out.println("Congratulations! You are exempt from the final exam.");
        } else {
            System.out.println("You are not exempt from the final exam.");
        }

        reader.close();
    }
}
