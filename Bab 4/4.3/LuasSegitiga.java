import java.util.Scanner;

public class LuasSegitiga{
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        
        System.out.print("Masukkan panjang alas: ");
        double alas = Scanner.nextDouble();
        
        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = Scanner.nextDouble();
        
        // Menggunakan 0.5 atau (1.0/2.0) agar pembagian tidak menjadi integer division (0)
        double luas = 0.5 * alas * tinggi;
        
        System.out.println("Luas segitiga adalah: " + luas);
    }
}