import java.util.Scanner;

public class Soal6_OperasiMatriks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] matriksA = null;
        int[][] matriksB = null;
        char pilihan;

        do {
            System.out.println("\n=== MENU OPERASI MATRIKS ===");
            System.out.println("a. Masukkan Matriks A");
            System.out.println("b. Masukkan Matriks B");
            System.out.println("c. Tampilkan A + B");
            System.out.println("d. Tampilkan A - B");
            System.out.println("e. Tampilkan A * B");
            System.out.println("f. Keluar");
            System.out.print("Pilih opsi (a-f): ");
            pilihan = Character.toLowerCase(input.next().charAt(0));

            switch (pilihan) {
                case 'a':
                    matriksA = inputMatriks(input, "A");
                    break;
                case 'b':
                    matriksB = inputMatriks(input, "B");
                    break;
                case 'c':
                    if (cekSiap(matriksA, matriksB) && ukuranSama(matriksA, matriksB)) {
                        System.out.println("\nHasil A + B:");
                        tampilkanMatriks(tambahMatriks(matriksA, matriksB));
                    }
                    break;
                case 'd':
                    if (cekSiap(matriksA, matriksB) && ukuranSama(matriksA, matriksB)) {
                        System.out.println("\nHasil A - B:");
                        tampilkanMatriks(kurangMatriks(matriksA, matriksB));
                    }
                    break;
                case 'e':
                    if (cekSiap(matriksA, matriksB) && bisaDikali(matriksA, matriksB)) {
                        System.out.println("\nHasil A * B:");
                        tampilkanMatriks(kaliMatriks(matriksA, matriksB));
                    }
                    break;
                case 'f':
                    System.out.println("Program selesai. Sampai jumpa!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 'f');

        input.close();
    }

    public static int[][] inputMatriks(Scanner input, String nama) {
        System.out.print("Masukkan jumlah baris matriks " + nama + ": ");
        int baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom matriks " + nama + ": ");
        int kolom = input.nextInt();

        int[][] hasil = new int[baris][kolom];
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Elemen " + nama + "[" + i + "][" + j + "]: ");
                hasil[i][j] = input.nextInt();
            }
        }
        return hasil;
    }

    public static boolean cekSiap(int[][] a, int[][] b) {
        if (a == null || b == null) {
            System.out.println("Pastikan Matriks A dan Matriks B sudah diinput terlebih dahulu!");
            return false;
        }
        return true;
    }

    public static boolean ukuranSama(int[][] a, int[][] b) {
        if (a.length != b.length || a[0].length != b[0].length) {
            System.out.println("Ukuran baris dan kolom Matriks A dan B harus sama untuk operasi ini!");
            return false;
        }
        return true;
    }

    public static boolean bisaDikali(int[][] a, int[][] b) {
        if (a[0].length != b.length) {
            System.out.println("Jumlah kolom Matriks A harus sama dengan jumlah baris Matriks B!");
            return false;
        }
        return true;
    }

    public static int[][] tambahMatriks(int[][] a, int[][] b) {
        int baris = a.length;
        int kolom = a[0].length;
        int[][] hasil = new int[baris][kolom];
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasil[i][j] = a[i][j] + b[i][j];
            }
        }
        return hasil;
    }

    public static int[][] kurangMatriks(int[][] a, int[][] b) {
        int baris = a.length;
        int kolom = a[0].length;
        int[][] hasil = new int[baris][kolom];
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasil[i][j] = a[i][j] - b[i][j];
            }
        }
        return hasil;
    }

    public static int[][] kaliMatriks(int[][] a, int[][] b) {
        int barisA = a.length;
        int kolomA = a[0].length;
        int kolomB = b[0].length;
        int[][] hasil = new int[barisA][kolomB];

        for (int i = 0; i < barisA; i++) {
            for (int j = 0; j < kolomB; j++) {
                int sum = 0;
                for (int k = 0; k < kolomA; k++) {
                    sum += a[i][k] * b[k][j];
                }
                hasil[i][j] = sum;
            }
        }
        return hasil;
    }

    public static void tampilkanMatriks(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + (j < m[i].length - 1 ? ", " : ""));
            }
            System.out.println(" ]");
        }
    }
}