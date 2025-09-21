package bangunruang;

import bangundatar.PersegiPanjang;

public class Balok extends PersegiPanjang {
    private double tinggi;

    public Balok(double panjang, double lebar, double tinggi) {
        super(panjang, lebar);
        this.tinggi = tinggi;
    }

    public double volume() {
        // panjang * lebar * tinggi
        return super.luas() * tinggi;
    }

    public double luasPermukaan() {
        // 2 * (pl + pt + lt)
        return 2 * ((panjang * lebar) + (panjang * tinggi) + (lebar * tinggi));
    }
}