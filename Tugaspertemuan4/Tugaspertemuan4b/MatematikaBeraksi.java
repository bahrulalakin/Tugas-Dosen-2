public class MatematikaBeraksi {
    public static void main(String[] args) {
        MatematikaCanggih mtk = new MatematikaCanggih("230401010077", "Fauzan");

        mtk.pertambahan(12.5, 28.7, 14.2);
        mtk.pertambahan(12, 28, 14); 
        mtk.pertambahan(23, 34.5);   
        mtk.pertambahan(3.4, 9);     
        // Menguji metode pengurangan (overloading)
        mtk.pengurangan(20, 8);
        mtk.pengurangan(45.5, 5.2);

        
        mtk.perkalian(5.5, 3);
        mtk.pembagian(20, 4);
        mtk.modulus(10, 3);
    }
}