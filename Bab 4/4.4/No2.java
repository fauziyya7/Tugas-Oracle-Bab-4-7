public class No2 {
    public static void main(String[] args) {
        // Deklarasi string sesuai soal
        String s1 = "ABC";
        String s2 = new String("DEF");
        String s3 = "AB" + "C";

        // Menjalankan dan menampilkan hasil dari setiap pernyataan
        System.out.println("a. s1.compareTo(s2) = " + s1.compareTo(s2)); // Menghasilkan angka negatif
        System.out.println("b. s2.equals(s3)   = " + s2.equals(s3));   // Menghasilkan false
        System.out.println("c. s3 == s1        = " + (s3 == s1));      // Menghasilkan true
        System.out.println("d. s2.compareTo(s3) = " + s2.compareTo(s3)); // Menghasilkan angka positif
        System.out.println("e. s3.equals(s1)   = " + s3.equals(s1));   // Menghasilkan true
    }
}