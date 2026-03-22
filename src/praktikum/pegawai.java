package praktikum;

public class pegawai {
    private String nip; //menyimpan nip pegawai
    private String nama; //menyimpan nama pegawai
    private int jenisKelamin; //mentimpan jenis kelamin pegawai
    private double gajiPokok; //menyimpan gaji pokok
    private int jamLembur; //menyimpan jam lembur
    private int jumlahAnak; //menyimpan berpa banyak anak yang dimiliki pegawai

    private static double lembur = 100000; //nilai konstanta untuk lembur

    public void setNip(String nip){ //setter untuk mengisi nip
        this.nip = nip; //mengisi atribut nip dengan nilai parameter nip
    }

    public String getNip(){ //getter untuk mengambil nip
        return nip; //mengembalikan nilai nip
    }

    public void setNama(String nama){ //setter untuk nama
        this.nama = nama; //mengisi atribut nama dengan nilai parameter nama
    }

    public String getNama(){ //getter nama
        return nama; //kembalikan nilia nama
    }

    public void setJenisKelamin(int jenisKelamin){
        this.jenisKelamin = jenisKelamin; //mengisi atribut jenis kelamin dengan nilai parameter jenis kelamin
    }

    public int getJenisKelamin(){
        return jenisKelamin; //kembalikan jenis kelamin
    }

    public void setGajiPokok(double gajiPokok){
        this.gajiPokok = gajiPokok; //mengisi atribut gaji pokok dengan nailai parameter gajipokok
    }

    public double getGajiPokok(){
        return gajiPokok; //return gaji pokok
    }

    public void setJamLembur(int jamLembur){
        this.jamLembur = jamLembur; //mengisi atribut jamlembur dengan parameter jamlembur
    }

    public int getJamLembur(){
        return jamLembur; //return jam lebur
    }

    public void setJumlahAnak(int jumlahAnak){
        this.jumlahAnak = jumlahAnak; //mengisi atribut jumlah anak dengan parameter jumlahAnak
    }

    public int getJumlahAnak(){
        return jumlahAnak; //return jumlahAnak
    }

    public double gajiLembur(){ //method menghitung gajiLembur
        return jamLembur * lembur; //rumus untuk menghitung gajilembur
    }

    public double tunjanganKeluarga(){ //method menghitung tujangan keluarga
        return 0.1 * jumlahAnak * gajiPokok; //rumus menghitung tunjangan keluarga
    }

    public double totalGaji(){ //method menghitung total gaji
        return gajiPokok + gajiLembur() + tunjanganKeluarga(); //rumus menghitung total gaji
    }

    public String getJenisKelaminText(){
        if(jenisKelamin == 1){ //jika kodisi 1 maka jenis kelaminnya pria
            return "Pria";
        }else{
            return "Wanita"; //jika bukan maka wanita
        }
    }
}
