import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.time.Year;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;

public class InputBuku {
    private static final Scanner input = new Scanner(System.in);
    private static final ArrayList<Buku> daftarBuku = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Tambah Buku\n2. Tampilkan Buku\n3. Ubah Buku\n4. Hapus Buku\n5. Keluar");
            switch (bacaTeks("Pilih menu: ")) {
                case "1": tambahBuku(); break;
                case "2": tampilkanBuku(); break;
                case "3": ubahBuku(); break;
                case "4": hapusBuku(); break;
                case "5": return;
                default: System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    static void tambahBuku() {
        Buku buku = isiBuku(null);
        if (buku == null) return;
        daftarBuku.add(buku);
        System.out.println("Buku berhasil ditambahkan. ID: " + buku.getId());
    }

    // Membaca semua data. lama == null berarti buku baru.
    static Buku isiBuku(Buku lama) {
        String title = bacaTeks("title: ");
        List<String> authors = bacaDaftar("authors (pisahkan dengan ;): ");
        String publisher = bacaTeks("publisher: ");
        int year = bacaTahun();
        Integer pages = bacaPages();
        String isbn13 = bacaIsbn("isbn13 (Enter jika tidak ada): ", "[0-9]{13}");
        String isbn10 = bacaIsbn("isbn10 (Enter jika tidak ada): ", "[0-9]{9}[0-9X]");
        List<String> categories = bacaDaftar("categories (pisahkan dengan ;): ");

        String key = Buku.buildKey(title, authors, publisher, year, isbn13, isbn10);
        String idBaru = Buku.generateId(key);
        for (Buku b : daftarBuku) {
            if (b != lama && (b.getKey().equals(key) || b.getId().equals(idBaru))) {
                System.out.println("Buku ini sudah ada: " + b.getTitle() + ". Data tidak disimpan.");
                return null;
            }
        }
        // ID buku lama dipertahankan saat diubah
        String id = (lama == null) ? idBaru : lama.getId();
        return new Buku(id, title, authors, publisher, year, pages, isbn13, isbn10, categories);
    }

    static void tampilkanBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada buku.");
            return;
        }
        for (int i = 0; i < daftarBuku.size(); i++) {
            Buku b = daftarBuku.get(i);
            // Kolom: title | authors | year | pages
            System.out.println((i + 1) + ". " + b);
            System.out.println("   id        : " + b.getId());
            System.out.println("   publisher : " + b.getPubliser());
            System.out.println("   isbn13    : " + tampil(b.getIsbn13()));
            System.out.println("   isbn10    : " + tampil(b.getIsbn10()));
            System.out.println("   categories: " + String.join("; ", b.getCategories()));
        }
    }

    static void ubahBuku() {
        tampilkanBuku();
        if (daftarBuku.isEmpty()) return;

        int nomor = bacaAngka("Nomor buku yang diubah (0 = batal): ", 0, daftarBuku.size());
        if (nomor == 0) return;

        System.out.println("Masukkan data baru.");
        Buku baru = isiBuku(daftarBuku.get(nomor - 1));
        if (baru == null) return;
        daftarBuku.set(nomor - 1, baru);
        System.out.println("Buku berhasil diubah.");
    }

    static void hapusBuku() {
        tampilkanBuku();
        if (daftarBuku.isEmpty()) return;

        int nomor = bacaAngka("Nomor buku yang dihapus (0 = batal): ", 0, daftarBuku.size());
        if (nomor == 0) return;

        String yakin = bacaTeks("Yakin hapus? (y/n): ");
        if (yakin.equalsIgnoreCase("y")) {
            Buku dihapus = daftarBuku.remove(nomor - 1);
            System.out.println("Dihapus: " + dihapus.getTitle());
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    // Meminta teks sampai tidak kosong
    static String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();
            if (!teks.isEmpty()) return teks;
            System.out.println("Input tidak boleh kosong.");
        }
    }

    // Meminta angka sampai berada dalam rentang min..max
    static int bacaAngka(String pesan, int min, int max) {
        while (true) {
            try {
                int angka = Integer.parseInt(bacaTeks(pesan));
                if (angka >= min && angka <= max) return angka;
                System.out.println("Angka harus antara " + min + " dan " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    static int bacaTahun() {
        return bacaAngka("year: ", 1, Year.now().getValue());
    }

    // Boleh kosong (null) sesuai tipe Integer di class Buku
    static Integer bacaPages() {
        while (true) {
            System.out.print("pages (Enter jika tidak ada): ");
            String teks = input.nextLine().trim();
            if (teks.isEmpty()) return null;
            try {
                int pages = Integer.parseInt(teks);
                if (pages > 0) return pages;
            } catch (NumberFormatException e) {
                // pesan ditampilkan di bawah
            }
            System.out.println("Pages harus berupa angka lebih dari 0.");
        }
    }

    // ISBN disimpan sebagai teks agar angka 0 di depan tidak hilang
    static String bacaIsbn(String pesan, String pola) {
        while (true) {
            System.out.print(pesan);
            String isbn = input.nextLine().trim().replace("-", "").toUpperCase();
            if (isbn.isEmpty()) return null;
            if (isbn.matches(pola)) return isbn;
            System.out.println("Format ISBN salah.");
        }
    }

    static List<String> bacaDaftar(String pesan) {
        while (true) {
            List<String> hasil = Arrays.stream(bacaTeks(pesan).split(";"))
                .map(String::trim)
                .filter(t -> !t.isEmpty())
                .collect(Collectors.toList());
            if (!hasil.isEmpty()) return hasil;
            System.out.println("Isi minimal satu.");
        }
    }

    static String tampil(String teks) {
        return (teks == null) ? "-" : teks;
    }
}

