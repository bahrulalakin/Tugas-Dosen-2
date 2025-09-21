package bangunruang;

import bangundatar.Persegi;

public class Kubus extends Persegi {

    public Kubus(double sisi) {
        // 'super(sisi)' memanggil constructor dari parent class (Persegi)
        super(sisi);
    }

    public double volume() {
        // sisi * sisi * sisi
        return super.luas() * sisi;
    }

    public double luasPermukaan() {
        // 6 * luas sisi
        return 6 * super.luas();
    }
}