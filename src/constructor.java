public class constructor {

    String name;

    constructor(String nama){
          this.name = nama;
//        System.out.println("Hallo ini dieksekusi dari constructor" + nama);

    }
    public static void main(String[] args) {
        constructor play = new constructor(" Ubaidillah");
        constructor play1 = new constructor("Reindra yuza");
        System.out.println("Hello" + play.name);
        System.out.println("Hell0 " + play1.name);
    }
}
