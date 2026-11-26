import java.util.Arrays;
import java.util.Scanner;

public class Soal4_Anagram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan string pertama: ");
        String str1 = input.nextLine();

        System.out.print("Masukkan string kedua: ");
        String str2 = input.nextLine();

    
        String bersih1 = str1.replaceAll("[^a-zA-Z]", "").toLowerCase();
        String bersih2 = str2.replaceAll("[^a-zA-Z]", "").toLowerCase();

       
        char[] arr1 = bersih1.toCharArray();
        char[] arr2 = bersih2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if (Arrays.equals(arr1, arr2)) {
            System.out.println("\"" + str1 + "\" adalah ANAGRAM dari \"" + str2 + "\".");
        } else {
            System.out.println("\"" + str1 + "\" BUKAN anagram dari \"" + str2 + "\".");
        }

        input.close();
    }
    
}
