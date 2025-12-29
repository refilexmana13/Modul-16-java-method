public class parameters {
    static String myMethod(String fullName, int umur){
        System.out.println(fullName + "Yuza");
        System.out.println("Umur saya " + umur + " Tahun");
        return fullName + umur; // digunakan jika "static String myMethod" tapi jika "static void" tidak bisa.

    }
    public static void main(String[] args) {
        String data = myMethod("Ubaidillah ", 3);
        System.out.println(data); // untuk mengetahui inputan apa di line 8
    }
}
//