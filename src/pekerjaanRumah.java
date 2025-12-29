import java.util.Arrays;
import java.util.Locale;

public class pekerjaanRumah {
    // BERDASARKAN CLUE yang diberikan di LMS
    //Buat method isAnagram
    //Menerima 2 parameter ( String )
    public static boolean isAnagram(String a, String b){
        //ubah string menjadi lowercase
        a = a.toLowerCase();
        b = b.toLowerCase();

        // Ubah String menjadi array of char
        char[] arrayA = a.toCharArray();
        char[] arrayB = b.toCharArray();

        // Urutkan Array
        Arrays.sort(arrayA);
        Arrays.sort(arrayB);

        // Bandingkan kedua array tersebut
        return Arrays.equals(arrayA, arrayB);
    }
    public static void main(String[] args) {
        System.out.println(isAnagram("CAT", " "));
        System.out.println(isAnagram("CAT", "atc"));
        System.out.println(isAnagram("CAT", "cta"));
        System.out.println(isAnagram("CAR", "CAT"));
    }

}
