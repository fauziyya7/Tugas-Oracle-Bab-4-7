import java.util.Scanner;

public class BusSekolah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah orang yang mendaftar: ");
        int totalOrang = input.nextInt();
        
        int kapasitasBus = 45;
        
        int jumlahBus = totalOrang / kapasitasBus;
        
        int naikVan = totalOrang % kapasitasBus;
        
        System.out.println("Jumlah bus yang diperlukan: " + jumlahBus);
        System.out.println("Total jumlah orang yang harus naik van: " + naikVan);
    }
}