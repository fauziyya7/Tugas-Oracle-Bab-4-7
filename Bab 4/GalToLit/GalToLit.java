import java.util.Scanner;

public class GalToLit {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk menerima input dari user
        Scanner in = new Scanner(System.in);
        
        // Meminta pengguna memasukkan jumlah galon
        System.out.print("Masukkan jumlah galon: ");
        
        // declare variables
        double gallons = in.nextDouble(); // Mengambil input angka desimal dari user
        double liters = 0;
        
        // add your calculation here
        liters = gallons * 3.785;
        
        // output the result to user
        System.out.println(gallons + " gallons equals " + liters + " liters");
        
        // Menutup scanner
        in.close();
    }
}