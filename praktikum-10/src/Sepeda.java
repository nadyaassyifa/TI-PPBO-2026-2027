public class Sepeda extends Kendaraan {

    public Sepeda(String merek) {
        super(merek);
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        return 25000 * hari;
    }
}