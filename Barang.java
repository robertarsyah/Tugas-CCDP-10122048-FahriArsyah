/**
 * Kelas Barang merepresentasikan entitas data barang dalam sebuah inventaris
 * dengan atribut nama, kode barang, dan jumlah stok.
 */
public class Barang {

    private String nama;
    private String kode;
    private int stok;

    /**
     * Konstruktor untuk membuat objek Barang baru.
     *
     * @param nama Nama barang.
     * @param kode Kode unik barang.
     * @param stok Jumlah stok awal barang.
     */
    public Barang(String nama, String kode, int stok) {
        this.nama = nama;
        this.kode = kode;
        this.stok = stok;
    }

    /**
     * Mengambil nama barang.
     *
     * @return Nama barang.
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mengambil kode barang.
     *
     * @return Kode unik barang.
     */
    public String getKode() {
        return kode;
    }

    /**
     * Mengambil jumlah stok barang saat ini.
     *
     * @return Jumlah stok barang (integer).
     */
    public int getStok() {
        return stok;
    }
    
    /**
     * Mengatur jumlah stok barang.
     * Metode ini sering digunakan untuk update stok.
     *
     * @param stok Jumlah stok baru.
     */
    public void setStok(int stok) {
        this.stok = stok;
    }

    /**
     * Mengembalikan representasi string dari objek Barang.
     *
     * @return String berisi informasi lengkap barang.
     */
    @Override
    public String toString() {
        return "Barang{" +
                "Nama='" + nama + '\'' +
                ", Kode='" + kode + '\'' +
                ", Stok=" + stok +
                '}';
    }
}