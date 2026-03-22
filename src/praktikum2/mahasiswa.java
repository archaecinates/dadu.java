package praktikum2;

public class mahasiswa {
    private String nim, nama, alamat; //atribut untuk mengyimpan nim, nama, alamat
    private dosen dpa; //atribut untuk menyimpan objek dosen sebagai dpa

    public mahasiswa(String Nim, String Nama, String Alamat){ //constructor untuk menngisi semua data mahasiswa
        this.nim = Nim; //mengisi atribut nim dari parameter Nim
        this.nama = Nama; //mengisi atribut nama dari parameter Nama
        this.alamat = Alamat; //mengisi atribut alamat dari parameter Alamat
    }

    public void setNim(String nim){ //method setter untuk mengubah nilai nim
        this.nim = nim; //mengisi atribut nim dengan nilai baru
    }
    public void setNama(String nama){
        this.nama=nama;  //mengisi atribut nama dengan nilai baru
    }
    public void setAlamat(String alamat){
        this.alamat=alamat;  //mengisi atribut alamat dengan nilai baru
    }
    public void setDpa(dosen dpa){
        this.dpa=dpa;  //mengisi atribut dpa dengan objek dosen
    }

    public String getNim(){ //method getter untuk mengambil nim
        return nim; //mengembalikan nilai nim
    }

    public String getNama() { //method getter untuk mengambil nama
        return nama; //mengembalikan nilai nama
    }

    public String getAlamat() { //method getter untuk mengambil alamat
        return alamat; //mengembalikan nilai alamat
    }

    public dosen getdosen() { //method getter untuk mengambil objek dosen
        return dpa; //mengembalikan objek dosen menjadi dpa][
    }
}
