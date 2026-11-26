public class RumusRumus {
    public static void main(String[] args) {
        
        // Kita inisialisasi dulu nilai variabelnya (contoh angka bebas)
        double x = 2.0;
        double y = 3.0;
        double z = 10.0;

        // a. a = akar(x^5 - 6) / 4
        double a = Math.sqrt(Math.pow(x, 5) - 6) / 4;
        System.out.println("Hasil a = " + a);

        // b. b = x^y - 6^x
        double b = Math.pow(x, y) - Math.pow(6, x);
        System.out.println("Hasil b = " + b);

        // c. c = 4 * cos(z/5) - sin(x^2)
        double c = 4 * Math.cos(z / 5.0) - Math.sin(Math.pow(x, 2));
        System.out.println("Hasil c = " + c);

        // d. d = x^4 - akar(6x - y^3)
        double d = Math.pow(x, 4) - Math.sqrt(6 * x - Math.pow(y, 3));
        System.out.println("Hasil d = " + d);

        // e. e = 1 / (y - 1 / (x - 2^y))
        double e = 1.0 / (y - (1.0 / (x - Math.pow(2, y))));
        System.out.println("Hasil e = " + e);

        // f. f = 7 * (cos(akar(5 - sin(akar(3x - 4)))))
        double f = 7 * Math.cos(Math.sqrt(5 - Math.sin(Math.sqrt(3 * x - 4))));
        System.out.println("Hasil f = " + f);
    }
}