public class MatematikaCanggih extends Matematika {
    private String nim;
    private String nama;

    public MatematikaCanggih(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        System.out.println("Objek MatematikaCanggih dibuat oleh: " + this.nama + " (" + this.nim + ")");
        System.out.println("==================================================");
    }
    
    // Metode tambahan yang hanya ada di kelas ini
    void perkalian(double a, double b) {
        System.out.println("Perkalian " + a + " * " + b + " = " + (a * b));
    }

    void pembagian(double a, double b) {
        if (b != 0) {
            System.out.println("Pembagian " + a + " / " + b + " = " + (a / b));
        } else {
            System.out.println("Error: Pembagian dengan nol tidak diizinkan.");
        }
    }
    
    void modulus(double a, double b) {
        System.out.println("Modulus " + a + " % " + b + " = " + (a % b));
    }
}