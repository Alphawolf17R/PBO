// =====================================================
// INHERITANCE
// KasTabungan dan KasUsaha mewarisi atribut dan method
// dari Kas, lalu meng-override method tertentu.
// =====================================================
public class KasInheritance {

    // Parameter bertipe Kas, jadi bisa menerima objek subclass mana pun.
    public static void jalankanInheritance(Kas kasUtama) {
        KasTabungan tabungan = new KasTabungan("Tabungan Liburan", 250000, 5);
        tabungan.tambahMasuk(100000);
        tabungan.tambahBunga();

        KasUsaha usaha = new KasUsaha("Kas Usaha", 1000000, 200000);
        usaha.tambahMasuk(500000);
        boolean diterima = usaha.tambahKeluar(300000); // akan ditolak

        System.out.println("\n===== INHERITANCE =====");
        System.out.println("- " + kasUtama.getNama()
                + " | saldo Rp" + kasUtama.getSaldo()
                + " | status " + kasUtama.getStatus());
        System.out.println("- " + tabungan.getNama()
                + " | saldo Rp" + tabungan.getSaldo()
                + " | status " + tabungan.getStatus());
        System.out.println("- " + usaha.getNama()
                + " | saldo Rp" + usaha.getSaldo()
                + " | status " + usaha.getStatus());
        System.out.println("Bunga tabungan: " + tabungan.getBunga() + "%");
        System.out.println("Pengeluaran Rp300000 di Kas Usaha: "
                + (diterima ? "diterima" : "ditolak (melebihi batas Rp200000)"));
    }
}
