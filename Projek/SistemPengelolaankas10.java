import java.util.ArrayList;
import java.util.Scanner;

// =====================================================
// PROGRAM UTAMA — SISTEM PENGELOLAAN KAS
// P3: switch | P5/6: class, getter/setter, constructor
// P7: inheritance & polymorphism
// =====================================================
public class SistemPengelolaankas10 {
    static Scanner input = new Scanner(System.in);

    // POLYMORPHISM: list bertipe Kas dapat menyimpan objek KasTabungan / KasUsaha
    static ArrayList<Kas> daftarKas = new ArrayList<>();

    static void tampilkanMenu() {
        System.out.println("\n===== SISTEM PENGELOLAAN KAS =====");
        System.out.println("1. Info kas");
        System.out.println("2. Uang masuk");
        System.out.println("3. Uang keluar");
        System.out.println("4. Riwayat pengeluaran");
        System.out.println("5. Ubah nama kas");
        System.out.println("6. Kembali ke menu awal");
        System.out.print("Pilih menu: ");
    }

    static void infoKas(Kas kas) {
        System.out.println("\n===== INFO KAS =====");
        System.out.println("Nama kas     : " + kas.getNama());
        // POLYMORPHISM: getJenis() yang jalan tergantung objek aslinya
        System.out.println("Jenis kas    : " + kas.getJenis());
        System.out.println("Total masuk  : Rp" + kas.getTotalMasuk());
        System.out.println("Total keluar : Rp" + kas.getTotalKeluar());
        System.out.println("Saldo        : Rp" + kas.getSaldo());
        // POLYMORPHISM: getStatus() yang jalan tergantung objek aslinya
        System.out.println("Status       : " + kas.getStatus());

        // INHERITANCE: data/method khusus milik subclass
        if (kas instanceof KasTabungan) {
            KasTabungan tabungan = (KasTabungan) kas;
            System.out.println("Bunga        : " + tabungan.getBunga() + "%");
            System.out.println("Estimasi bunga: Rp" + tabungan.hitungBunga());
        } else if (kas instanceof KasUsaha) {
            KasUsaha usaha = (KasUsaha) kas;
            System.out.println("Batas keluar : Rp" + usaha.getBatasKeluar() + " per transaksi");
        }
    }

    static void tampilkanRiwayat(Kas kas) {
        System.out.println("\n===== RIWAYAT PENGELUARAN =====");
        if (kas.getRiwayatKeluar().isEmpty()) {
            System.out.println("Belum ada pengeluaran.");
            return;
        }

        for (int i = 0; i < kas.getRiwayatKeluar().size(); i++) {
            System.out.println((i + 1) + ". Rp" + kas.getRiwayatKeluar().get(i));
        }
        System.out.println("Total keluar: Rp" + kas.getTotalKeluar());
    }

    static Kas buatKasBaru() {
        input.nextLine(); // buang sisa enter dari nextInt()
        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.println("Pilih jenis kas:");
        System.out.println("1. Kas Biasa");
        System.out.println("2. Kas Tabungan");
        System.out.println("3. Kas Usaha");
        System.out.print("Pilih: ");
        int jenis = input.nextInt();

        System.out.print("Saldo awal : Rp");
        long saldoAwal = input.nextLong();

        // POLYMORPHISM: variabel bertipe Kas menampung objek subclass
        Kas kas;
        switch (jenis) {
            case 2:
                System.out.print("Bunga (%): ");
                double bunga = input.nextDouble();
                kas = new KasTabungan(nama, saldoAwal, bunga); // INHERITANCE + POLYMORPHISM
                break;
            case 3:
                System.out.print("Batas keluar per transaksi: Rp");
                long batasKeluar = input.nextLong();
                kas = new KasUsaha(nama, saldoAwal, batasKeluar); // INHERITANCE + POLYMORPHISM
                break;
            case 1:
            default:
                kas = new Kas(nama, saldoAwal);
                break;
        }

        daftarKas.add(kas);
        System.out.println("\nKas berhasil dibuat dan disimpan!");
        return kas;
    }

    static Kas pilihKas() {
        if (daftarKas.isEmpty()) {
            System.out.println("Belum ada kas tersimpan.");
            return null;
        }

        System.out.println("\n===== DAFTAR KAS TERSIMPAN =====");
        for (int i = 0; i < daftarKas.size(); i++) {
            Kas k = daftarKas.get(i);
            // POLYMORPHISM: getJenis() dan getStatus() mengikuti objek aslinya
            System.out.println((i + 1) + ". " + k.getNama()
                    + " | " + k.getJenis()
                    + " | Saldo: Rp" + k.getSaldo()
                    + " | Status: " + k.getStatus());
        }
        System.out.print("Pilih nomor kas: ");
        int pilih = input.nextInt();

        if (pilih < 1 || pilih > daftarKas.size()) {
            System.out.println("Pilihan tidak valid!");
            return null;
        }

        Kas dipilih = daftarKas.get(pilih - 1);
        System.out.println("Kas dipilih: " + dipilih.getNama());
        return dipilih;
    }

    static void kelolaKas(Kas kasAktif) {
        infoKas(kasAktif);
        int menu = 0;
        while (menu != 6) {
            tampilkanMenu();
            menu = input.nextInt();

            switch (menu) {
                case 1:
                    infoKas(kasAktif);
                    break;
                case 2:
                    System.out.print("Jumlah masuk (Rp): ");
                    long masuk = input.nextLong();
                    if (kasAktif.tambahMasuk(masuk)) {
                        System.out.println("Berhasil! Saldo: Rp" + kasAktif.getSaldo());
                    } else {
                        System.out.println("Jumlah tidak valid!");
                    }
                    break;
                case 3:
                    System.out.print("Jumlah keluar (Rp): ");
                    long keluar = input.nextLong();
                    // POLYMORPHISM: KasUsaha memakai tambahKeluar() versi override
                    if (kasAktif.tambahKeluar(keluar)) {
                        System.out.println("Berhasil! Saldo: Rp" + kasAktif.getSaldo());
                    } else {
                        System.out.println("Jumlah tidak valid / saldo tidak cukup / melebihi batas!");
                    }
                    break;
                case 4:
                    tampilkanRiwayat(kasAktif);
                    break;
                case 5:
                    input.nextLine(); // buang sisa enter dari nextInt()
                    System.out.print("Nama kas baru: ");
                    String namaBaru = input.nextLine();
                    kasAktif.setNama(namaBaru);
                    System.out.println("Nama kas sekarang: " + kasAktif.getNama());
                    break;
                case 6:
                    System.out.println("Kembali ke menu awal...");
                    break;
                default:
                    System.out.println("Menu tidak tersedia!");
            }
        }
    }

    public static void main(String[] args) {
        Kas kasAktif = null;

        while (true) {
            System.out.println("\n===== MENU AWAL =====");
            System.out.println("1. Buat kas baru");
            System.out.println("2. Pilih kas tersimpan");
            System.out.println("3. Info kas aktif");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int awal = input.nextInt();

            switch (awal) {
                case 1:
                    kasAktif = buatKasBaru();
                    kelolaKas(kasAktif);
                    break;
                case 2:
                    Kas dipilih = pilihKas();
                    if (dipilih != null) {
                        kasAktif = dipilih;
                        kelolaKas(kasAktif);
                    }
                    break;
                case 3:
                    if (kasAktif == null) {
                        System.out.println("Belum ada kas. Silakan buat/pilih kas dulu.");
                    } else {
                        infoKas(kasAktif);
                    }
                    break;
                case 4:
                    System.out.println("Terima kasih!");
                    input.close();
                    return;
                default:
                    System.out.println("Menu tidak tersedia!");
            }
        }
    }
}
