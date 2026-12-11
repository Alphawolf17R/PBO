// =====================================================
// POLYMORPHISM
// Satu variabel bertipe Kas bisa menampung objek:
// Kas, KasTabungan, atau KasUsaha.
// Method yang dipanggil tetap method milik objek aslinya.
// =====================================================
public class KasPolymorphism {

    // Parameter bertipe Kas, tetapi bisa menerima semua subclass-nya.
    // Ini salah satu bentuk polymorphism (upcasting).
    private static void cetakInfo(Kas kas) {
        System.out.println("Nama   : " + kas.getNama());
        System.out.println("Saldo  : Rp" + kas.getSaldo());
        System.out.println("Status : " + kas.getStatus()); // override berjalan di sini
        System.out.println("----------------------------------------");
    }

    public static void main(String[] args) {
        // Bisa dijalankan sendiri: java KasPolymorphism
        jalankanPolymorphism();
    }

    // Method ini juga dipanggil dari menu program utama.
    public static void jalankanPolymorphism() {
        // Array bertipe Kas[] menampung objek dari class yang berbeda.
        Kas[] daftarKas = {
            new Kas("Kas Harian", 150000),
            new KasTabungan("Tabungan Liburan", 750000, 5),
            new KasUsaha("Kas Usaha", 1500000, 200000)
        };

        System.out.println("===== POLYMORPHISM: getStatus() =====");
        for (Kas kas : daftarKas) {
            cetakInfo(kas);
        }

        System.out.println("===== POLYMORPHISM: tambahKeluar() =====");
        for (Kas kas : daftarKas) {
            boolean berhasil = kas.tambahKeluar(300000);

            System.out.println(kas.getNama() + " -> " +
                (berhasil
                    ? "berhasil, saldo sekarang Rp" + kas.getSaldo()
                    : "ditolak (saldo tidak cukup / melebihi batas)"));

            System.out.println("Status sekarang: " + kas.getStatus());
            System.out.println("----------------------------------------");
        }
    }
}
