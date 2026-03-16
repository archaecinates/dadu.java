package praktikum;

import java.util.Scanner;

public class daduMain {
    public static void main(String[] args) { //method main

        Scanner input = new Scanner(System.in);

        dadu d = new dadu(); //membuat objek d dari kelas dadu

        System.out.print("Jumlah lemparan : ");
        int N = input.nextInt(); //menyimpan jumlah lemparan yang diinput user ke variabel N

        int[] frek = new int[13]; //membuat array frekuensi dengan ukuran 13 untuk menyimpan jumlah kemunculan hasil dadu

        for (int i = 0; i < N; i++) { //perulangan sebanyak jumlah lemparan yang dimasukkan user
            int hasil = d.lempar(); //memanggil method lempar dari objek d untuk menghasilkan nilai dadu
            frek[hasil]++; //menambah nilai frekuensi pada indeks hasil
        }
        System.out.println("Distribusi jumlah 2 sisi dadu adalah");

        for (int i = 2; i <= 12; i++) { //perulangan untuk menampilkan hasil dari jumlah dadu 2 sampai 12
            System.out.print(i + " : "); //menampilkan angka hasil jumlah dadu
            for (int j = 0; j < frek[i]; j++) { //perulangan untuk mencetak bintang sesuai jumlah frekuensi
                System.out.print("*"); //mencetak bintang untuk grafik frekuensi
            }
            System.out.println(); //pindah baris setelah cetak bintang
        }

    }
}