package praktikum;
import java.util.Random;

public class dadu {

    private int sisi1; //atribut untuk menyimpan nilai sisi dadu pertama
    private int sisi2; //atribut untuk menyimpan nilai sisi dadu kedua

        Random rand = new Random(); //membuat objek Random untuk menghasilkan angka acak

        public dadu() { //constructor
            sisi1 = 1; //memberi nilai awal sisi1 = 1
            sisi2 = 1; //memberi nilai awal sisi2 = 1
        }

        public int getSisi1() { // getter sisi1
            return sisi1; //mengembalikan sisi1
        }

        public int getSisi2() { //getter sisi2
            return sisi2; //mengembalikan sisi2
        }

        public void setSisi1(int sisi1) { //setter sisi1
            this.sisi1 = sisi1; //mengisi atribut sisi1 dengan nilai parameter sisi1
        }

        public void setSisi2(int sisi2) { //setter sisi2
            this.sisi2 = sisi2; //mengisi atribut sisi1 dengan nilai parameter sisi1
        }

        public int lempar() { // method lempar

            sisi1 = rand.nextInt(6) + 1; //menghasilkan angka random 1 sampai 6 untuk sisi1
            sisi2 = rand.nextInt(6) + 1; //menghasilkan angka random 1 sampai 6 untuk sisi2

            return sisi1 + sisi2; //mengembalikan jumlah dari kedua sisi dadu
        }
    }
