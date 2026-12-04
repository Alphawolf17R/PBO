public class gamePetualangan extends game {
    private int jumlahLevel;

    public gamePetualangan(String nama, String platform, int tahunRilis, int jumlahLevel) {
        super(nama, platform, tahunRilis);
        this.jumlahLevel = jumlahLevel;
    }

    @Override
    public void mainkan() {
        // Memanggil metode PROTECTED milik superclass menggunakan super
        super.catatLogAktivitas("Menjelajah");
        System.out.println("-> " + nama + " menjelajahi " + getPerangkat() + " sebanyak " + jumlahLevel + " level.");
    }
}
