package praktikum;

public class programStudi {
    private String kode_prodi, nama_prodi; //atribut untuk menyimpankode_prodi dan nama_prodi bertipe String
    private pegawai ketua_prodi; //atribut untuk menyimpan objek pegawai sebagai ketua_prodi

    public programStudi(String kode, String nama, pegawai ketua){ //constructor untuk mengisi data
        this.kode_prodi = kode; //mengisi atribut kode_prodi dari parameter kode
        this.nama_prodi = nama; //mengisi atribut nama_prodi dari parameter nama
        this.ketua_prodi = ketua; //mengisi atribut ketua_prodi dari parameter ketua
    }
    public String getKode_prodi(){ //method getter untuk menampilkan kode_prodi
        return kode_prodi; //mengembalikan nilai kode_prodi
    }
    public String getNama_prodi(){ //method getter untuk menampilkan nama_prodi
        return nama_prodi; //mengembalikan nilai nama_prodi
    }
    public pegawai getKetua_prodi(){ //method getter untuk menampilam ketua_prodi
        return ketua_prodi; //mengembalikan nilai ketua_prodi
    }
}
