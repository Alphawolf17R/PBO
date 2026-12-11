import java.util.Scanner;

// =====================================================
// PROGRAM UTAMA — SISTEM PENGELOLAAN KAS (simpel)
// P3: switch | P5/6: memakai class & getter/setter | P7: inheritance & overriding
// =====================================================
public class SistemPengelolaankas10 {
    static Scanner input = new Scanner(System.in);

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
        System.out.println("Jenis kas    : " + kas.getJenis()); // polymorphism
        System.out.println("Total masuk  : Rp" + kas.getTotalMasuk());
        System.out.println("Total keluar : Rp" + kas.getTotalKeluar());
        System.out.println("Saldo        : Rp" + kas.getSaldo());
        System.out.println("Status       : " + kas.getStatus()); // polymorphism (override)

        // Info tambahan sesuai jenis kas (inheritance: subclass punya data/method sendiri)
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

    public static void main(String[] args) {
        Kas kasAktif = null;

        while (true) {
            System.out.println("\n===== MENU AWAL =====");
            System.out.println("1. Buat / pilih jenis kas");
            System.out.println("2. Info kas");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            int awal = input.nextInt();

            if (awal == 1) {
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

                switch (jenis) {
                    case 2:
                        System.out.print("Bunga (%): ");
                        double bunga = input.nextDouble();
                        kasAktif = new KasTabungan(nama, saldoAwal, bunga);
                        break;
                    case 3:
                        System.out.print("Batas keluar per transaksi: Rp");
                        long batasKeluar = input.nextLong();
                        kasAktif = new KasUsaha(nama, saldoAwal, batasKeluar);
                        break;
                    case 1:
                    default:
                        kasAktif = new Kas(nama, saldoAwal);
                        break;
                }

                System.out.println("\nKas berhasil dibuat!");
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
                            if (kasAktif.tambahKeluar(keluar)) {
                                System.out.println("Berhasil! Saldo: Rp" + kasAktif.getSaldo());
                            } else {
                                System.out.println("Jumlah tidak valid / saldo tidak cukup!");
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
            } else if (awal == 2) {
                if (kasAktif == null) {
                    System.out.println("Belum ada kas. Silakan buat/pilih jenis kas dulu.");
                } else {
                    infoKas(kasAktif);
                }
            } else if (awal == 3) {
                System.out.println("Terima kasih!");
                break;
            } else {
                System.out.println("Menu tidak tersedia!");
            }
        }
    }
}
