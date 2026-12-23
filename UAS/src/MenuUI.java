import java.util.List;
import java.util.Scanner;

public class MenuUI {

    // Dipanggil dari Main
    public static void jalankan(List<Buku> daftarBuku, Scanner input) {
        int pilihan;
        do {
            tampilkanMenu();
            pilihan = bacaPilihan(input);

            switch (pilihan) {
                case 1: System.out.println("Fitur tambah belum tersedia."); break;
                case 2: tampilkanBuku(daftarBuku); break;
                case 3: menuSorting(daftarBuku, input); break;
                case 4: menuSearching(daftarBuku, input); break;
                case 0: System.out.println("Terima kasih!"); break;
                default: System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 0);
    }

    public static void tampilkanMenu() {
        System.out.println("\n=== MENU PERPUSTAKAAN ===");
        System.out.println("1. Tambah Buku");
        System.out.println("2. Tampilkan Buku");
        System.out.println("3. Urutkan Buku");
        System.out.println("4. Cari Buku");
        System.out.println("0. Keluar");
    }

    public static void menuSorting(List<Buku> daftarBuku, Scanner input) {
        System.out.println("\n--- URUTKAN BUKU ---");
        System.out.println("1. Berdasarkan Judul");
        System.out.println("2. Berdasarkan Tahun");
        System.out.println("0. Kembali");

        switch (bacaPilihan(input)) {
            case 1:
                SortBuku.urutkanJudul(daftarBuku);
                tampilkanBuku(daftarBuku);
                break;
            case 2:
                SortBuku.urutkanTahun(daftarBuku);
                tampilkanBuku(daftarBuku);
                break;
            case 0: break;
            default: System.out.println("Pilihan tidak tersedia.");
        }
    }

    public static void menuSearching(List<Buku> daftarBuku, Scanner input) {
        System.out.println("\n--- CARI BUKU ---");
        System.out.println("1. Berdasarkan Judul/Penulis");
        System.out.println("2. Berdasarkan Tahun");
        System.out.println("0. Kembali");

        switch (bacaPilihan(input)) {
            case 1: System.out.println("Cari judul/penulis belum tersedia."); break;
            case 2: System.out.println("Cari tahun belum tersedia."); break;
            case 0: break;
            default: System.out.println("Pilihan tidak tersedia.");
        }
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

    public static void tampilkanBuku(List<Buku> daftarBuku) {
        if (daftarBuku == null || daftarBuku.isEmpty()) {
            System.out.println("Tidak ada buku untuk ditampilkan.");
            return;
        }
        System.out.printf("%n%-4s %-30s | %-22s | %-5s | %5s%n",
                "No", "Judul", "Penulis", "Tahun", "Hal");
        int no = 1;
        for (Buku b : daftarBuku) {
            System.out.printf("%-4d %s%n", no++, b.toString());
        }
    }
}
