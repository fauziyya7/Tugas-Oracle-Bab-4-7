import java.util.Scanner;

public class CatRuangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan tinggi ruangan (kaki): ");
        double tinggi = input.nextDouble();

        System.out.print("Masukkan panjang ruangan (kaki): ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar ruangan (kaki): ");
        double lebar = input.nextDouble();

     
        double totalLuas = (2 * tinggi * panjang) + (2 * tinggi * lebar) + (panjang * lebar);

    
        int butuh5LiterSaja = (int) Math.ceil(totalLuas / 1500.0);
        int butuh1LiterSaja = (int) Math.ceil(totalLuas / 300.0);

       
        int optimal5L = 0;
        int optimal1L = butuh1LiterSaja;
        int biayaTermurah = optimal1L * 4;

        for (int i = 0; i <= butuh5LiterSaja; i++) {
            double sisaLuas = totalLuas - (i * 1500.0);
            int kaleng1L = (sisaLuas > 0) ? (int) Math.ceil(sisaLuas / 300.0) : 0;
            int biaya = (i * 15) + (kaleng1L * 4);

            if (biaya < biayaTermurah) {
                biayaTermurah = biaya;
                optimal5L = i;
                optimal1L = kaleng1L;
            }
        }

        System.out.println("\nTotal luas yang harus dicat: " + totalLuas + " kaki persegi");
        System.out.println("Jika hanya ember 5 liter: " + butuh5LiterSaja + " ember");
        System.out.println("Jika hanya ember 1 liter: " + butuh1LiterSaja + " ember");
        System.out.println("Pembelian paling optimal: " + optimal5L + " ember (5 liter) dan " + optimal1L + " ember (1 liter)");
        System.out.println("Total biaya optimal: $" + biayaTermurah);

        input.close();
    }
}