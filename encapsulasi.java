package programperpustakaan;
public class encapsulasi {

    protected int stok;

    // Constructor
    public encapsulasi(int stokAwal) {
        this.stok = stokAwal;
    }

    // Getter → mengambil nilai stok
    public int getStok() {
        return stok;
    }

    // Setter → mengubah nilai stok
    public void setStok(int stok) {
        this.stok = stok;
    }

    // Method proses peminjaman
    public boolean pinjamBuku(int jumlah) {
        // Ekspresi logika
        if(jumlah > 0){
            if (jumlah <= stok) {
                stok -= jumlah; 
                return true;
            }
            return false;
        } else {
            return false;
        }
        
    }
}
