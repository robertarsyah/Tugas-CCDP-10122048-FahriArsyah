import java.util.ArrayList;
import java.util.List;

/**
 * Kelas ManajemenInventaris digunakan untuk mengelola data barang inventaris.
 * Kelas ini menyediakan fungsionalitas untuk menambah, menampilkan, dan menghapus barang.
 */
public class ManajemenInventaris {

    private List<Barang> daftarBarang;

    /**
     * Konstruktor untuk inisialisasi daftar barang.
     */
    public ManajemenInventaris() {
        daftarBarang = new ArrayList<>();
    }

    /**
     * Menambahkan barang baru ke dalam daftar inventaris.
     *
     * @param barang Objek Barang yang akan ditambahkan.
     */
    public void tambahBarang(Barang barang) {
        daftarBarang.add(barang);
    }

    /**
     * Menampilkan seluruh daftar barang yang ada di inventaris ke konsol.
     */
    public void tampilkanBarang() {
        if (daftarBarang.isEmpty()) {
            System.out.println("Inventaris kosong. Belum ada data barang.");
        } else {
            for (Barang b : daftarBarang) {
                System.out.println(b);
            }
        }
    }

    /**
     * Menghapus barang dari inventaris berdasarkan kode unik barang.
     *
     * @param kode Kode barang yang ingin dihapus.
     * @return true jika barang ditemukan dan berhasil dihapus, false jika tidak ditemukan.
     */
    public boolean hapusBarang(String kode) {
        for (Barang b : daftarBarang) {
            if (b.getKode().equals(kode)) {
                daftarBarang.remove(b);
                return true;
            }
        }
        return false;
    }
}