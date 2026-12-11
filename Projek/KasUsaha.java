// =====================================================
// INHERITANCE: KasUsaha mewarisi (extends) class Kas
// POLYMORPHISM: override tambahKeluar(), getJenis(), dan getStatus()
// =====================================================
public class KasUsaha extends Kas { // <-- INHERITANCE
    private long batasKeluar; // batas maksimal per transaksi

    public KasUsaha(String nama, long saldoAwal, long batasKeluar) {
        super(nama, saldoAwal); // INHERITANCE: memanggil constructor superclass (Kas)
        this.batasKeluar = batasKeluar;
    }

    public long getBatasKeluar() { return batasKeluar; }

    public void setBatasKeluar(long batasKeluar) {
        if (batasKeluar > 0) this.batasKeluar = batasKeluar;
    }

    // POLYMORPHISM: menimpa tambahKeluar() dengan aturan batas keluar khusus usaha
    @Override
    public boolean tambahKeluar(long jumlah) {
        if (jumlah > batasKeluar) return false;
        return super.tambahKeluar(jumlah); // INHERITANCE: memakai logika induk
    }

    @Override // POLYMORPHISM: bentuk getJenis() khusus KasUsaha
    public String getJenis() {
        return "Kas Usaha";
    }

    @Override // POLYMORPHISM: bentuk getStatus() khusus KasUsaha
    public String getStatus() {
        if (getSaldo() >= 1000000) return "LANCAR (USAHA)";
        if (getSaldo() >= 10000) return "CUKUP (USAHA)";
        return "MENIPIS (USAHA)";
    }
}
