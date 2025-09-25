// File: Lingkaran.java (di package bangundatar)
package bangundatar;

import bangun.bangun;

public class Lingkaran extends bangun {
    protected double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }

    @Override
    public double keliling() {
        return 2 * Math.PI * jariJari;
    }
}