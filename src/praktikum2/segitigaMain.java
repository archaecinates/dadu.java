package praktikum2;

import java.util.Scanner;

public class segitigaMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("masukkan titik A: ");
        System.out.print("x1: ");
        double x1 = input.nextDouble(); //baca dan simpan nilai x1
        System.out.print("y1: ");
        double y1 = input.nextDouble(); //baca dan simpan nilai y1
        System.out.println("masukkan titik B: ");
        System.out.print("x2: ");
        double x2 = input.nextDouble(); //baca dan simpan nilai x2
        System.out.print("y2: ");
        double y2 = input.nextDouble(); //baca dan simpan nilai y2
        System.out.println("masukkan titik C: ");
        System.out.print("x3: ");
        double x3 = input.nextDouble(); //baca dan simpan nilai x3
        System.out.print("y3: ");
        double y3 = input.nextDouble(); //baca dan simpan nilai y3

        titik A = new titik(x1, y1); //membuat objek A dengan titik koordinat x1, y1
        titik B = new titik(x2, y2); //membuat objek B dengan titik koordinat x2, y2
        titik C = new titik(x3, y3); //membuat objek C dengan titik koordinat x3, y3

        segitiga seg1 = new segitiga(A, B, C); //membuat objek segitiga bernama seg1 dari 3 titik yaitu A, B, C
        System.out.println(seg1.hitungLuas()); //memanggil method hitungLuas dan menampilkan
    }
}
