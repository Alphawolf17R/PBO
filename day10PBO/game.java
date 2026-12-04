public class game {
    // Public: Bisa diakses dari mana saja
    public String nama;

    // Private: Hanya bisa diakses di dalam kelas game ini saja
    private String platform;
    private int tahunRilis;

    public game(String nama, String platform, int tahunRilis) {
        this.nama = nama;
        this.platform = platform;
        this.tahunRilis = tahunRilis;
    }

    // Getter public untuk atribut private
    public int getTahunRilis() {
        return tahunRilis;
    }

    // Metode PROTECTED: Hanya bisa dipanggil oleh game dan Subclass-nya
    protected String getPerangkat() {
        return platform;
    }

    // Metode PROTECTED: Hanya boleh dipicu oleh kelas internal atau turunan
    protected void catatLogAktivitas(String jenisAktivitas) {
        System.out.println("[LOG INTERNAL] " + nama + " melakukan aktivitas: " + jenisAktivitas + " di " + platform);
    }

    // Metode PUBLIC yang akan di-override (Polymorphism)
    public void mainkan() {
        catatLogAktivitas("mainkan umum");
    }

    public void info() {
        System.out.println("Nama: " + nama + " | platform: " + platform + " | Tahun rilis: " + tahunRilis);
    }
}
