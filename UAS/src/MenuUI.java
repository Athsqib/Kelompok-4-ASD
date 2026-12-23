import java.util.ArrayList;
import java.util.Scanner;

public class MenuUI {

    // Dipanggil dari Main
    public static void jalankan(ArrayList<Buku> daftarBuku, Scanner input) {
        int pilihan;
        do {
            tampilkanMenu();
            pilihan = bacaPilihan(input);

            switch (pilihan) {
                case 1: System.out.println("Fitur tambah belum tersedia."); break;
                case 2: tampilkanBuku(daftarBuku); break;
                case 3: System.out.println("Fitur urut judul belum tersedia."); break;
                case 4: System.out.println("Fitur urut tahun belum tersedia."); break;
                case 5: System.out.println("Fitur cari belum tersedia."); break;
                case 0: System.out.println("Terima kasih!"); break;
                default: System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 0);
    }

    public static void tampilkanMenu() {
        System.out.println("\n=== MENU PERPUSTAKAAN ===");
        System.out.println("1. Tambah Buku");
        System.out.println("2. Tampilkan Buku");
        System.out.println("3. Urutkan Berdasarkan Judul");
        System.out.println("4. Urutkan Berdasarkan Tahun");
        System.out.println("5. Cari Buku");
        System.out.println("0. Keluar");
    }

    // Diulang kalau yang diketik bukan angka
    public static int bacaPilihan(Scanner input) {
        while (true) {
            System.out.print("Pilih menu: ");
            if (!input.hasNextLine()) return 0;
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka, ya.");
            }
        }
    }

    public static void tampilkanBuku(ArrayList<Buku> daftarBuku) {
        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada data buku.");
            return;
        }
        System.out.printf("%n%-4s %-30s | %-22s | %-4s | %5s%n",
                "No", "Judul", "Penulis", "Tahun", "Hal");
        int no = 1;
        for (Buku b : daftarBuku) {
            System.out.printf("%-4d %s%n", no++, b.toString());
        }
    }
}
