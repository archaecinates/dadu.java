package praktikum2;

public class segitiga {
    private titik TitikA, TitikB, TitikC; //atribut untuk menyimpan 3 titik
    private double sisiA, sisiB, sisiC; //atribut untuk menyimpan panjang sisi

    public segitiga(titik satu, titik dua, titik tiga){ //constructor untuk membuat objek segitiga dari 3 titik
        TitikA = satu; //mengisi TitikA dari parameter satu
        TitikB = dua; //mengisi TitikB dari parameter dua
        TitikC = tiga; //mengisi TitikC dari parameter tiga
    }

    public double hitungSisi(titik A, titik B){ //method untuk menghitung jarak antara 2 titik
        double x1, y1, x2, y2; //variable untuk koordinat bertipe double

        x1 = A.getX(); y1=A.getY(); //ambil koordinat titik A
        x2 = B.getX(); y2= B.getY(); //ambil koordinat titik B
        return Math.sqrt(Math.pow(x1-x2, 2)+Math.pow(y1-y2, 2)); //rumus jarak
    }

    public double hitungKeliling(){ //method untuk menghitung keliling segitiga
        sisiA = hitungSisi(TitikA, TitikB); //sisi AB
        sisiB = hitungSisi(TitikA, TitikC); //sisi AC
        sisiC = hitungSisi(TitikB, TitikC); //sisi BC
        return sisiA+sisiB+sisiC; //jumlah untuk semua sisi
    }

    public double hitungLuas(){ //method untuk menghitung luas segitiga
        double s = hitungKeliling()/2; //s = setengah keliling

        return Math.sqrt(s*(s-sisiA)*(s-sisiB)*(s-sisiC)); //rumus Heron
    }
}
