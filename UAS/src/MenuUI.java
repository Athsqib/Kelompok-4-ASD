import java.util.ArrayList;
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
                case 1: tambahBuku(daftarBuku, input); break;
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
        System.out.println("1. Berdasarkan ID");
        System.out.println("2. Berdasarkan Judul");
        System.out.println("3. Berdasarkan Penulis");
        System.out.println("4. Berdasarkan Penerbit");
        System.out.println("5. Berdasarkan ISBN");
        System.out.println("6. Berdasarkan Kategori");
        System.out.println("0. Kembali");

        int jenis = bacaPilihan(input);
        if (jenis == 0) return;
        if (jenis < 1 || jenis > 6) {
            System.out.println("Pilihan tidak tersedia.");
            return;
        }

        // Binary Search hanya bisa untuk judul
        int metode = 1;
        if (jenis == 2) {
            System.out.println("1. Linear Search (sebagian judul)");
            System.out.println("2. Binary Search (judul lengkap)");
            metode = bacaPilihan(input);
            if (metode != 1 && metode != 2) {
                System.out.println("Pilihan tidak tersedia.");
                return;
            }
        }

        String kunci = bacaTeks(input, "Kata kunci: ");
        if (jenis == 5) kunci = kunci.replace("-", "");

        if (metode == 2) {
            tampilkanBuku(new BinarySearch(daftarBuku).cariBerdasarkanJudul(kunci));
        } else {
            tampilkanBuku(LinearSearch.linearSearch(daftarBuku, jenis, kunci));
        }
    }

    public static void tambahBuku(List<Buku> daftarBuku, Scanner input) {
        System.out.println("\n--- TAMBAH BUKU ---");
        String judul = bacaWajib(input, "Judul: ");
        List<String> penulis = bacaDaftar(input, "Penulis (pisahkan dengan koma): ");
        String penerbit = bacaWajib(input, "Penerbit: ");
        int tahun = bacaAngka(input, "Tahun terbit: ", false);
        Integer halaman = bacaAngka(input, "Jumlah halaman (boleh kosong): ", true);
        String isbn13 = bacaIsbn(input, "ISBN-13 (boleh kosong): ", "[0-9]{13}");
        String isbn10 = bacaIsbn(input, "ISBN-10 (boleh kosong): ", "[0-9]{9}[0-9X]");
        List<String> kategori = bacaDaftar(input, "Kategori (pisahkan dengan koma): ");

        String id = Buku.generateId(
                Buku.buildKey(judul, penulis, penerbit, tahun, isbn13, isbn10));
        Buku baru = new Buku(id, judul, penulis, penerbit, tahun, halaman,
                isbn13, isbn10, kategori);

        // Buku dianggap sama kalau ID-nya sama
        if (daftarBuku.contains(baru)) {
            System.out.println("Buku sudah ada di daftar.");
            return;
        }
        daftarBuku.add(baru);
        System.out.println("Buku berhasil ditambahkan. ID: " + id);
    }

    private static String bacaTeks(Scanner input, String pesan) {
        System.out.print(pesan);
        return input.hasNextLine() ? input.nextLine().trim() : "";
    }

    private static String bacaWajib(Scanner input, String pesan) {
        while (true) {
            String teks = bacaTeks(input, pesan);
            if (!teks.isEmpty() || !input.hasNextLine()) return teks;
            System.out.println("Tidak boleh kosong.");
        }
    }

    private static List<String> bacaDaftar(Scanner input, String pesan) {
        List<String> hasil = new ArrayList<>();
        for (String bagian : bacaWajib(input, pesan).split(",")) {
            if (!bagian.trim().isEmpty()) hasil.add(bagian.trim());
        }
        return hasil;
    }

    // Angka harus lebih dari 0; null kalau boleh kosong dan dikosongkan
    private static Integer bacaAngka(Scanner input, String pesan, boolean bolehKosong) {
        while (true) {
            String teks = bacaTeks(input, pesan);
            if (teks.isEmpty() && bolehKosong) return null;
            try {
                int angka = Integer.parseInt(teks);
                if (angka > 0) return angka;
            } catch (NumberFormatException e) {
                // pesan ditampilkan di bawah
            }
            System.out.println("Masukkan angka lebih dari 0.");
        }
    }

    private static String bacaIsbn(Scanner input, String pesan, String pola) {
        while (true) {
            String isbn = bacaTeks(input, pesan).replace("-", "").toUpperCase();
            if (isbn.isEmpty()) return null;
            if (isbn.matches(pola)) return isbn;
            System.out.println("Format ISBN salah.");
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
