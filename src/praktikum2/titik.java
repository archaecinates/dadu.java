package praktikum2;

public class titik {
    private double x, y; //atribut x dan y bertipe double

    public titik (double absis, double ordinat){ //constructor inisialisasi objek titik
        x=absis; //mengisi nilai x dengan parameter absis
        y=ordinat; //mengisis nilai y dengan parameter ordinat
    }
    public void setX (int absis){ //menthod setter untuk mengubah nilai x
        x=absis; //mengisi x dengan nilai baru
    }
    public void setY(int ordinat){ //method setter untuk mengubah nilai y
        y=ordinat; //mengisi y dengan nilai baru
    }
    public double getX(){ //method getter untuk mengambil nilai x
        return x; //mengembalikan nilai x
    }
    public double getY(){ //method getter untuk mengambil nilai y
        return y; //mengembalikan nilai y
    }
}
