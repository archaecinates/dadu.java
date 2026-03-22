package praktikum2;

public class dosen {
    private String npp, nama, alamat, email; //atribut untuk menyimpan npp, nama, alamat, email bertipe String

    public dosen(String Npp, String Nama, String Alamat, String Email){ //constructor untuk mengisi semua data dosen
        npp = Npp; //mengisi atrubut npp dari parameter Npp
        nama = Nama; //mengisi atribut nama dari parameter Nama
        alamat = Alamat; //mengisi atribut alamat dari parameter Alamat
        email = Email; //mengisi atribut email dari parameter Email
    }
    public void setNpp(String npp){ //method setter untuk mengubah nilai npp
        this.npp = npp; //mengisi atribut npp dari parameter npp
    }
    public void setNama(String nama){
        this.nama = nama; //mengisi atribut nama dari parameter nama
    }
    public void setAlamat(String alamat){
        this.alamat = alamat; //mengisi atribut alamat dari parameter alamat
    }
    public void setEmail(String email){
        this.email = email; //mengisi atribut email dari parameter email
    }

    public String getNpp(){ //method getter untuk mengambil nilai npp
        return npp; //mengembalikan nilai npp
    }
    public String getNama(){ //method getter untuk mengambil nilai nama
        return nama; //mengembalikan nilai nama
    }
    public String getAlamat(){ //method getter untuk mengambil nilai alamat
        return alamat; //mengembalikan nilai alamat
    }
    public String getEmail(){ //method getter untuk mengambil nilai email
        return email; //mengembalikan nlai email
    }
}
