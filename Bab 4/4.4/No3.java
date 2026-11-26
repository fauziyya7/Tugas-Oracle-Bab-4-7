public class No3 {
;    public static void main(String[] args) {
        // 1. Mendeklarasikan dan menginstansiasi dua object String yang terpisah
        String kataPertama = "Belajar";
        String kataKedua = "Java";

        // 2. Menggabungkan keduanya dan menetapkannya ke object String ketiga
        // Kita tambahkan spasi (" ") di tengahnya agar hasilnya lebih rapi
        String hasilGabung = kataPertama + " " + kataKedua; 
        
        // Atau bisa juga menggunakan method .concat():
        // String hasilGabung = kataPertama.concat(" ").concat(kataKedua);

        // 3. Menampilkan hasil ke terminal
        System.out.println("String 1: " + kataPertama);
        System.out.println("String 2: " + kataKedua);
        System.out.println("Hasil Penggabungan (String 3): " + hasilGabung);
    }
}