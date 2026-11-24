public class RentalDemo {
    public static void main(String[] args) {

        Kendaraan[] daftar = {
                new Mobil("Avanza"),
                new Motor("KLX"),
                new Mobil("Xenia"),
                new Sepeda("Polygon"),
                new Jeep("Jeep Wrangler")
        };

        int hari = 5;
        double total = 0;

        for (Kendaraan k : daftar) {
            double biaya = k.hitungBiayaSewa(hari);

            System.out.println("Kendaraan : " + k.merek);
            System.out.println("Biaya sewa : Rp" + biaya);

            total += biaya;

            if (k instanceof BisaOffroad) {
                ((BisaOffroad) k).jelajahOffroad();
            }

            System.out.println("--------------------");
        }

        System.out.println("Total biaya sewa : Rp" + total);
    }
}