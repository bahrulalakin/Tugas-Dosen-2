package bangunruang;

import bangundatar.Lingkaran;

public class Tabung extends Lingkaran {
    private double tinggi;

    public Tabung(double jariJari, double tinggi) {
        super(jariJari);
        this.tinggi = tinggi;
    }

    public double volume() {
        // Luas alas (lingkaran) * tinggi
        return super.luas() * tinggi;
    }

    public double luasPermukaan() {
        // 2 * Luas Alas + Luas Selimut
        // (2 * pi * r^2) + (2 * pi * r * t)
        return (2 * super.luas()) + (super.keliling() * tinggi);
    }
}