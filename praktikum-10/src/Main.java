import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nominal belanja: Rp ");
        double jumlah = input.nextDouble();

        MetodePembayaran[] metode = {
                new Tunai(),
                new KartuKredit(),
                new EWallet(),
                new KartuKredit()
        };

        double totalTerendah = Double.MAX_VALUE;
        String metodeTerbaik = "";

        System.out.println("\n===== HASIL PEMBAYARAN =====");

        for (MetodePembayaran m : metode) {

            System.out.println("\n----------------------------");

            m.prosesPembayaran(jumlah);

            double cashback = 0;

            if (m instanceof BisaCashback) {
                BisaCashback cb = (BisaCashback) m;

                cashback = cb.hitungCashback(jumlah);

                System.out.printf(
                        "Cashback          : Rp %,.0f%n", cashback
                );
            }

            double totalBersih =
                    jumlah + m.hitungBiayaAdmin(jumlah) - cashback;

            System.out.printf(
                    "Total Bersih      : Rp %,.0f%n", totalBersih
            );

            if (totalBersih < totalTerendah) {
                totalTerendah = totalBersih;
                metodeTerbaik = m.namaMetode;
            }
        }

        System.out.println("\n===== METODE TERBAIK =====");
        System.out.println("Metode pembayaran termurah: " + metodeTerbaik);
        System.out.printf(
                "Total pembayaran bersih  : Rp %,.0f%n", totalTerendah
        );

        input.close();
    }
}