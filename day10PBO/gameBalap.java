public class gameBalap extends game {
    private int jumlahMobil;

    public gameBalap(String nama, String platform, int tahunRilis, int jumlahMobil) {
        super(nama, platform, tahunRilis);
        this.jumlahMobil = jumlahMobil;
    }

    @Override
    public void mainkan() {
        // Memanggil metode PROTECTED milik superclass
        catatLogAktivitas("Balapan");
        System.out.println("-> " + nama + " (rilis " + getTahunRilis() + ") balapan di " + getPerangkat() + " dengan " + jumlahMobil + " mobil.");
    }
}
