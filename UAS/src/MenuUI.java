import java.nio.file.Paths;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class MenuUI {

    // Dipanggil dari Main
    public static void jalankan(List<Buku> daftarBuku, Scanner input) {
        int pilihan;
        do {
            tampilkanMenu();
            pilihan = bacaPilihan(input);

            switch (pilihan) {
                case 1: menuTambahBuku(daftarBuku, input); break;
                case 2: tampilkanBuku(daftarBuku); break;
                case 3: menuSorting(daftarBuku, input); break;
                case 4: menuSearching(daftarBuku, input); break;
                case 5: ubahBuku(daftarBuku, input); break;
                case 6: hapusBuku(daftarBuku, input); break;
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
        System.out.println("5. Ubah Buku");
        System.out.println("6. Hapus Buku");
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

    // Sub-menu: input manual atau baca dari file CSV
    public static void menuTambahBuku(List<Buku> daftarBuku, Scanner input) {
        System.out.println("\n--- TAMBAH BUKU ---");
        System.out.println("1. Input Manual");
        System.out.println("2. Baca dari File CSV");
        System.out.println("0. Kembali");

        switch (bacaPilihan(input)) {
            case 1: tambahBuku(daftarBuku, input); break;
            case 2: tambahBukuDariCsv(daftarBuku, input); break;
            case 0: break;
            default: System.out.println("Pilihan tidak tersedia.");
        }
    }

    // Urutan kolom: id,title,authors,publisher,year,pages,isbn13,isbn10,categories
    public static void tambahBukuDariCsv(List<Buku> daftarBuku, Scanner input) {
        String nama = bacaTeks(input, "Nama file CSV (Enter = books_9field.csv): ");
        if (nama.isEmpty()) nama = "books_9field.csv";

        Path path = cariPathCsv(nama);
        if (path == null) {
            System.out.println("File tidak ditemukan. Simpan di folder UAS.");
            return;
        }

        // Kunci buku yang sudah ada, supaya cek duplikat cepat
        Set<String> sudahAda = new HashSet<>();
        for (Buku b : daftarBuku) sudahAda.add(b.getId());

        int ditambah = 0;
        int dilewati = 0;
        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            br.readLine(); // baris judul kolom
            String baris;
            while ((baris = br.readLine()) != null) {
                if (baris.trim().isEmpty()) continue;
                Buku buku = parseBukuCsv(pecahBarisCsv(baris));
                if (buku != null && sudahAda.add(buku.getId())) {
                    daftarBuku.add(buku);
                    ditambah++;
                } else {
                    dilewati++;
                }
            }
            System.out.println("Berhasil ditambah: " + ditambah
                    + " | Dilewati (duplikat/tidak lengkap): " + dilewati);
        } catch (IOException e) {
            System.out.println("Gagal membaca CSV: " + e.getMessage());
        }
    }

    // Dicoba dari folder proyek, folder UAS, dan folder UAS/src
    private static Path cariPathCsv(String nama) {
        Path[] kandidat = {Paths.get(nama), Paths.get("UAS", nama), Paths.get("..", nama)};
        for (Path p : kandidat) {
            if (Files.isRegularFile(p)) return p;
        }
        return null;
    }

    private static Buku parseBukuCsv(List<String> kolom) {
        if (kolom.size() < 9) return null;

        String judul = kolom.get(1).trim();
        List<String> penulis = pecahSubDaftar(kolom.get(2));
        String penerbit = kolom.get(3).trim();
        Integer tahun = parseIntAman(kolom.get(4));
        if (judul.isEmpty() || tahun == null) return null;

        Integer halaman = parseIntAman(kolom.get(5));
        String isbn13 = kosongJadiNull(kolom.get(6));
        String isbn10 = kosongJadiNull(kolom.get(7));
        List<String> kategori = pecahSubDaftar(kolom.get(8));

        String id = kolom.get(0).trim();
        if (id.isEmpty()) {
            id = Buku.generateId(
                    Buku.buildKey(judul, penulis, penerbit, tahun, isbn13, isbn10));
        }
        return new Buku(id, judul, penulis, penerbit, tahun, halaman,
                isbn13, isbn10, kategori);
    }

    private static List<String> pecahSubDaftar(String teks) {
        List<String> hasil = new ArrayList<>();
        for (String item : teks.split(";")) {
            if (!item.trim().isEmpty()) hasil.add(item.trim());
        }
        return hasil;
    }

    private static Integer parseIntAman(String teks) {
        try {
            int angka = Integer.parseInt(teks.trim());
            return angka > 0 ? angka : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static String kosongJadiNull(String teks) {
        return teks.trim().isEmpty() ? null : teks.trim();
    }

    // Memisah kolom; koma di dalam tanda kutip tidak dianggap pemisah
    private static List<String> pecahBarisCsv(String baris) {
        List<String> hasil = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean dalamKutip = false;

        for (int i = 0; i < baris.length(); i++) {
            char c = baris.charAt(i);
            if (c == '"') {
                if (dalamKutip && i + 1 < baris.length() && baris.charAt(i + 1) == '"') {
                    sb.append('"'); // "" berarti satu tanda kutip
                    i++;
                } else {
                    dalamKutip = !dalamKutip;
                }
            } else if (c == ',' && !dalamKutip) {
                hasil.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        hasil.add(sb.toString());
        return hasil;
    }

    public static void tambahBuku(List<Buku> daftarBuku, Scanner input) {
        System.out.println("\n--- TAMBAH BUKU ---");
        Buku baru = isiBuku(input, null);

        // Buku dianggap sama kalau ID atau kuncinya sama
        for (Buku b : daftarBuku) {
            if (b.equals(baru) || b.getKey().equals(baru.getKey())) {
                System.out.println("Buku sudah ada di daftar.");
                return;
            }
        }
        daftarBuku.add(baru);
        System.out.println("Buku berhasil ditambahkan. ID: " + baru.getId());
    }

    // Membaca data buku; idLama == null berarti buku baru
    private static Buku isiBuku(Scanner input, String idLama) {
        String judul = bacaWajib(input, "Judul: ");
        List<String> penulis = bacaDaftar(input, "Penulis (pisahkan dengan koma): ");
        String penerbit = bacaWajib(input, "Penerbit: ");
        int tahun = bacaAngka(input, "Tahun terbit: ", false);
        Integer halaman = bacaAngka(input, "Jumlah halaman (boleh kosong): ", true);
        String isbn13 = bacaIsbn(input, "ISBN-13 (boleh kosong): ", "[0-9]{13}");
        String isbn10 = bacaIsbn(input, "ISBN-10 (boleh kosong): ", "[0-9]{9}[0-9X]");
        List<String> kategori = bacaDaftar(input, "Kategori (pisahkan dengan koma): ");

        String id = (idLama != null) ? idLama : Buku.generateId(
                Buku.buildKey(judul, penulis, penerbit, tahun, isbn13, isbn10));
        return new Buku(id, judul, penulis, penerbit, tahun, halaman,
                isbn13, isbn10, kategori);
    }

    // Cari lewat judul dulu, lalu pilih nomornya; null kalau batal
    private static Buku pilihBuku(List<Buku> daftarBuku, Scanner input) {
        String kunci = bacaTeks(input, "Judul (boleh sebagian): ");
        if (kunci.isEmpty()) return null;
        List<Buku> hasil = LinearSearch.linearSearch(daftarBuku, 2, kunci);
        tampilkanBuku(hasil);
        if (hasil.isEmpty()) return null;

        System.out.println("Ketik nomor buku, atau 0 untuk batal.");
        int nomor = bacaPilihan(input);
        if (nomor < 1 || nomor > hasil.size()) return null;
        return hasil.get(nomor - 1);
    }

    public static void ubahBuku(List<Buku> daftarBuku, Scanner input) {
        System.out.println("\n--- UBAH BUKU ---");
        Buku lama = pilihBuku(daftarBuku, input);
        if (lama == null) {
            System.out.println("Tidak ada buku yang diubah.");
            return;
        }
        if (!bacaTeks(input, "Isi ulang data buku ini? (y/n): ").equalsIgnoreCase("y")) {
            System.out.println("Perubahan dibatalkan.");
            return;
        }

        // ID lama dipertahankan
        Buku baru = isiBuku(input, lama.getId());
        for (Buku b : daftarBuku) {
            if (b != lama && b.getKey().equals(baru.getKey())) {
                System.out.println("Sudah ada buku yang sama. Data tidak diubah.");
                return;
            }
        }
        daftarBuku.set(daftarBuku.indexOf(lama), baru);
        System.out.println("Buku berhasil diubah.");
    }

    public static void hapusBuku(List<Buku> daftarBuku, Scanner input) {
        System.out.println("\n--- HAPUS BUKU ---");
        Buku buku = pilihBuku(daftarBuku, input);
        if (buku == null) {
            System.out.println("Tidak ada buku yang dihapus.");
            return;
        }
        String yakin = bacaTeks(input, "Yakin hapus \"" + buku.getTitle() + "\"? (y/n): ");
        if (yakin.equalsIgnoreCase("y")) {
            daftarBuku.remove(buku);
            System.out.println("Buku berhasil dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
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
