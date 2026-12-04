public class gameTembak extends game {
    private String senjataUtama;

    public gameTembak(String nama, String platform, int tahunRilis, String senjataUtama) {
        super(nama, platform, tahunRilis);
        this.senjataUtama = senjataUtama;
    }

    @Override
    public void mainkan() {
        // Memanggil metode PROTECTED milik superclass
        catatLogAktivitas("Menembak");
        System.out.println("-> " + nama + " bertempur di " + getPerangkat() + " menggunakan " + senjataUtama + ".");
    }
}
