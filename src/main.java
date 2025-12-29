public class main {
    public static void main(String[] args) {

        // CONTOH Standard Library Method
        System.out.println("Hello World");
        System.out.println(Math.max(5, 7));
        System.out.println("Square root of 16 is " + Math.sqrt(16));

        /* USER-Defined Method : untuk membuat method sendiri kita perlu mengetahui
        perintah atau sintax yang digunakan, contoh
                returnType methodName(){
                //methodBody
                }
         Penjelasan
         returnType-menentukan jenis nilai apa yang dikembalikan oleh Method,misal
         returnType suatu method adalah 'int' maka ia mengembalikan nilai integer.
         jika method tidak mengembalikan nilai, returnTypenya-Void.
         methodName-Pengidentifikasi yang digunakan untuk merujuk ke metode tertentu
         dalam suatu program.
         methodBody-Programming statement yg digunakan untuk melakukan beberapa tugas,
         methodbody ini diapit dalam kurung kurawal.
         Contoh sintax :
                  modifier static returnType nameMethod (parameter1,parameter2,..){
                  //method body
                  }
         modifier-jenis akses (public,private dsb)
         static-jika menggunakan kunci static, method ini dapat diakses tanpa object. Misal,
         metode sqrt() dari class Math standar adalah static, olehkrnaitu, kita dapat langsung
         memanggil Math.sqrt() tanpa membuat instance dari class Math.
         parameter1,parameter2 - nilai yg diteruskan ke suatu method
         */
        // contoh mengembalikan dengan Return
        /* int addNumber(){
           ...
           return sum;
           }
           contoh tidak mengembalikan apapun
           public void square(int a){
           int square = a * a;
           system.out.println("Square is:" + square);
           }
         */

    }
}
