package bangundatar;

public class Lingkaran {
    protected double jariJari;
    private final double PI = Math.PI;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    public double luas() {
        return PI * jariJari * jariJari;
    }

    public double keliling() {
        return 2 * PI * jariJari;
    }
}
