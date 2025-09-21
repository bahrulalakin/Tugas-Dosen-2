package bangunruang;

import bangundatar.Segitiga;

public class PrismaSegitiga extends Segitiga {
    private double tinggiPrisma;

    public PrismaSegitiga(double alas, double tinggiSegitiga, double sisiA, double sisiB, double sisiC, double tinggiPrisma) {
        super(alas, tinggiSegitiga, sisiA, sisiB, sisiC);
        this.tinggiPrisma = tinggiPrisma;
    }

    public double volume() {
        // Luas alas (segitiga) * tinggi prisma
        return super.luas() * tinggiPrisma;
    }

    public double luasPermukaan() {
        // (2 * Luas Alas) + (Keliling Alas * Tinggi Prisma)
        return (2 * super.luas()) + (super.keliling() * tinggiPrisma);
    }
}