import bangundatar.*;
import bangunruang.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- BANGUN DATAR ---");

        // 1. Persegi Panjang
        PersegiPanjang pp = new PersegiPanjang(10, 5);
        System.out.println("Persegi Panjang (10x5)");
        System.out.println("Luas: " + pp.luas());
        System.out.println("Keliling: " + pp.keliling());
        System.out.println();

        // 2. Segitiga
        Segitiga st = new Segitiga(6, 8, 6, 10, 10); // alas, tinggi, sisiA, sisiB, sisiC
        System.out.println("Segitiga (alas=6, tinggi=8)");
        System.out.println("Luas: " + st.luas());
        System.out.println("Keliling: " + st.keliling());
        System.out.println();

        // 3. Lingkaran
        Lingkaran lk = new Lingkaran(7);
        System.out.println("Lingkaran (jari-jari=7)");
        System.out.println("Luas: " + lk.luas());
        System.out.println("Keliling: " + lk.keliling());
        System.out.println();

        // 4. Persegi
        Persegi ps = new Persegi(5);
        System.out.println("Persegi (sisi=5)");
        System.out.println("Luas: " + ps.luas());
        System.out.println("Keliling: " + ps.keliling());
        System.out.println();


        System.out.println("--- BANGUN RUANG (INHERITANCE) ---");

        // 1. Balok
        Balok bl = new Balok(10, 5, 4);
        System.out.println("Balok (10x5x4)");
        System.out.println("Volume: " + bl.volume());
        System.out.println("Luas Permukaan: " + bl.luasPermukaan());
        System.out.println();
        
        // 2. Prisma Segitiga
        PrismaSegitiga psg = new PrismaSegitiga(6, 8, 6, 10, 10, 12);
        System.out.println("Prisma Segitiga (alas segitiga=6, tinggi segitiga=8, tinggi prisma=12)");
        System.out.println("Volume: " + psg.volume());
        System.out.println("Luas Permukaan: " + psg.luasPermukaan());
        System.out.println();
        
        // 3. Tabung
        Tabung tb = new Tabung(7, 10);
        System.out.println("Tabung (jari-jari=7, tinggi=10)");
        System.out.println("Volume: " + tb.volume());
        System.out.println("Luas Permukaan: " + tb.luasPermukaan());
        System.out.println();
        
        // 4. Kubus
        Kubus kb = new Kubus(5);
        System.out.println("Kubus (sisi=5)");
        System.out.println("Volume: " + kb.volume());
        System.out.println("Luas Permukaan: " + kb.luasPermukaan());
        System.out.println();
    }
}