import java.util.Scanner;

/**
 * Kelas MainAppInventaris berfungsi sebagai titik masuk utama program
 * untuk menjalankan aplikasi sistem manajemen inventaris barang.
 */
public class MainAppInventaris {

    /**
     * Metode utama untuk menjalankan program aplikasi inventaris.
     *
     * @param args Argumen baris perintah.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ManajemenInventaris manajemen = new ManajemenInventaris();
        int pilihan;

        do {
            System.out.println("\n===== SISTEM MANAJEMEN INVENTARIS =====");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Tampilkan Barang");
            System.out.println("3. Hapus Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan Nama Barang: ");
                    String nama = input.nextLine();
                    System.out.print("Masukkan Kode Barang: ");
                    String kode = input.nextLine();
                    System.out.print("Masukkan Jumlah Stok: ");
                    int stok = input.nextInt();
                    input.nextLine();
                    manajemen.tambahBarang(new Barang(nama, kode, stok));
                    System.out.println("Barang berhasil ditambahkan ke inventaris!");
                    break;

                case 2:
                    System.out.println("\nDaftar Barang Inventaris:");
                    manajemen.tampilkanBarang();
                    break;

                case 3:
                    System.out.print("Masukkan Kode Barang yang ingin dihapus: ");
                    String hapusKode = input.nextLine();
                    if (manajemen.hapusBarang(hapusKode)) {
                        System.out.println("Barang berhasil dihapus dari inventaris.");
                    } else {
                        System.out.println("Kode barang tidak ditemukan.");
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan sistem inventaris ini!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 4);
    }
}