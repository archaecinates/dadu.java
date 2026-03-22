package praktikum;

import java.util.Scanner;

public class pegawaiMain {

    public static void main(String[] args) { //method main

        Scanner input = new Scanner(System.in);

        pegawai[] p = new pegawai[5]; //array objek pegawai untuk menyimpan 5 pegawai

        for (int i = 0; i < 5; i++) { //perulangan untuk menginput 5 pegawai

            p[i] = new pegawai(); //membuat objek pegawai pada indeks ke-1

            System.out.println("\nMasukkan Data Pegawai ke-" + (i + 1));

            System.out.print("NIP: ");
            p[i].setNip(input.nextLine()); //menyimpan input ip ke atribut nip

            System.out.print("Nama: ");
            p[i].setNama(input.nextLine()); //menyimpan input nama ke atribut nama

            System.out.print("Jenis Kelamin (1=Pria,0=Wanita): ");
            p[i].setJenisKelamin(input.nextInt()); //menyimpan input jenis Kelamin ke atribut jenis Kelamin

            System.out.print("Gaji Pokok: ");
            p[i].setGajiPokok(input.nextDouble()); //menyimpan input gaji pokok ke atribut gajipokok

            System.out.print("Jam Lembur: ");
            p[i].setJamLembur(input.nextInt());// menyimpan input jam lembur ke atribut jamlembur

            System.out.print("Jumlah Anak: ");
            p[i].setJumlahAnak(input.nextInt()); // menyimpan input jumlah anak ke atribut jumlahAnak

            input.nextLine(); // membersihkan enter
        }

        System.out.println("\nLaporan Gaji");
        System.out.println("------------------------------------------------------------------");
        System.out.printf("%-3s %-6s %-10s %-15s %-5s %s\n", "No", "NIP", "Nama", "Jenis Kelamin", "Anak", "Total Gaji");

        for (int i = 0; i < 5; i++) { //perulangan untuk menampilkan data pegawai

            //menampilkan nip, nama, jenis kalamin, jumlah anak, dan total gaji
            System.out.printf("%-3d %-6s %-10s %-15s %-5d Rp.%-10.2f\n",
                    (i + 1), p[i].getNip(), p[i].getNama(), p[i].getJenisKelaminText(),
                    p[i].getJumlahAnak(), p[i].totalGaji());

        }
        programStudi prodi = new programStudi("IF", "Informatika", p[0]); //objek prodi untuk menyimpan nilai atribut programStudi
        System.out.println("data prodi: ");
        System.out.println("nama prodi: "+prodi.getNama_prodi()); //mengambil nama_prodi
        //mengambil nama dari ketua prodi, dan nip dari etua prodi
        System.out.println("ketua prodi: "+prodi.getKetua_prodi().getNama()+"("+prodi.getKetua_prodi().getNip()+")");
    }
}