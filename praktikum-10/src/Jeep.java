public class Jeep extends Kendaraan implements BisaOffroad {

    public Jeep(String merek) {
        super(merek);
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        return 500000 * hari;
    }

    @Override
    public void jelajahOffroad() {
        System.out.println(merek + " sedang menjelajah medan offroad");
    }
}