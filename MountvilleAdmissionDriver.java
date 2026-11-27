package soal5;

import java.util.Scanner;

/**
 * Driver class untuk menerima data akademik pendaftar dan menampilkan keputusan penerimaan.
 */
public class MountvilleAdmissionDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Apakah Anda valedictorian atau salutatorian? (true/false): ");
        boolean isTopRank = scanner.nextBoolean();

        System.out.print("Masukkan jumlah siswa di sekolah asal Anda: ");
        int schoolSize = scanner.nextInt();

        System.out.print("Masukkan nilai GPA Anda: ");
        double gpa = scanner.nextDouble();

        System.out.print("Masukkan skor SAT Anda: ");
        int satScore = scanner.nextInt();

        MountvilleAdmission applicant = new MountvilleAdmission(isTopRank, schoolSize, gpa, satScore);

        if (applicant.isAccepted()) {
            System.out.println("Selamat! Anda diterima di Mountville University.");
        } else {
            System.out.println("Maaf, Anda belum memenuhi kriteria penerimaan Mountville University.");
        }

        scanner.close();
    }
}
