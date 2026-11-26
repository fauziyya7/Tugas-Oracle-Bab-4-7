import java.util.Scanner;

public class Soal5_RataRataNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] nilai = new double[5];
        double total = 0;

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai tes ke-" + (i + 1) + " (0-100): ");
            nilai[i] = input.nextDouble();
            total += nilai[i];
        }

        double rataRata = total / nilai.length;
        System.out.println("\nRata-rata nilai mahasiswa: " + rataRata);

        input.close();
    }
}