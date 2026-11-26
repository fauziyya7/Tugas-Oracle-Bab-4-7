// Nomor 5
import java.util.Scanner;

public class MountvilleUniversity {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Apakah Anda valedictorian? (true/false): ");
        boolean isValedictorian = input.nextBoolean();

        System.out.print("Apakah Anda salutatorian? (true/false): ");
        boolean isSalutatorian = input.nextBoolean();

        System.out.print("Masukkan jumlah siswa di sekolah: ");
        int jumlahSiswa = input.nextInt();

        System.out.print("Masukkan GPA Anda: ");
        double gpa = input.nextDouble();

        System.out.print("Masukkan skor SAT Anda: ");
        int sat = input.nextInt();

        boolean diterima = ((isValedictorian || isSalutatorian) && jumlahSiswa >= 1400)
                || (gpa >= 4.0 && sat >= 1100)
                || (gpa >= 3.5 && sat >= 1300)
                || (gpa >= 3.0 && sat >= 1500);

        if (diterima) {
            System.out.println("Selamat! Anda diterima di Mountville University.");
        } else {
            System.out.println("Maaf, Anda belum diterima di Mountville University.");
        }

        input.close();
    }
}