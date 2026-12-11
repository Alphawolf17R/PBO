// =====================================================
// INHERITANCE: KasTabungan mewarisi (extends) class Kas
// POLYMORPHISM: override getJenis() dan getStatus()
// =====================================================
public class KasTabungan extends Kas { // <-- INHERITANCE
    private double bunga; // 
    
    public KasTabungan(String nama, long saldoAwal, double bunga){
        super(nama, saldoAwal); // INHERITANCE: memanggil constructor superclass (Kas)
        this.bunga = bunga;
    }
    public double getBunga() {
        return bunga;
    }
     public void setBunga(double bunga) {
        if (bunga >= 0) this.bunga = bunga;
    }

    
    public long hitungBunga() {
        return (long) (getSaldo() * bunga / 100);
    }

    public void tambahBunga() {
        long b = hitungBunga();
        if (b > 0) tambahMasuk(b); // INHERITANCE: memakai method warisan dari Kas
    }

    @Override // POLYMORPHISM: bentuk getJenis() khusus KasTabungan
    public String getJenis() {
        return "Kas Tabungan";
    }

    @Override // POLYMORPHISM: bentuk getStatus() khusus KasTabungan
    public String getStatus() {
        if (getSaldo() >= 500000) return "SEHAT (TABUNGAN)";
        return "MENIPIS (TABUNGAN)";
    }

}