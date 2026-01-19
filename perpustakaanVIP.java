package programperpustakaan;

// Menerapkan konsep INHERITANCE
public class perpustakaanVIP extends encapsulasi {

    // Constructor subclass
    public perpustakaanVIP(int stokAwal) {
        super(stokAwal);
    }

    @Override
    public boolean pinjamBuku(int jumlah) {

        if (jumlah <= getStok() + 2) {

            // Menggunakan setter tidak ada, jadi kita panggil logic induk
            return super.pinjamBuku(Math.min(jumlah, getStok()));
        } else {
            return false;
        }
    }
}