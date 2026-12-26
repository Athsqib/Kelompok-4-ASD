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

public class crud {

    // ---- CRUD Methods that accept daftarBuku and Scanner as parameters ----

    public static void tambahBuku(ArrayList<Buku> daftarBuku, Scanner input) {
        Buku buku = isiBuku(null, daftarBuku, input);
        if (buku == null) return;
        daftarBuku.add(buku);
        System.out.println("Buku berhasil ditambahkan. ID: " + buku.getId());
    }

    public static void tampilkanBuku(ArrayList<Buku> daftarBuku) {
        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada buku.");
            return;
        }
        for (int i = 0; i < daftarBuku.size(); i++) {
            Buku b = daftarBuku.get(i);
            System.out.println((i + 1) + ". " + b);
            System.out.println("   id        : " + b.getId());
            System.out.println("   publisher : " + b.getPubliser());
            System.out.println("   isbn13    : " + tampil(b.getIsbn13()));
            System.out.println("   isbn10    : " + tampil(b.getIsbn10()));
            System.out.println("   categories: " + String.join("; ", b.getCategories()));
        }
    }

    public static void ubahBuku(ArrayList<Buku> daftarBuku, Scanner input) {
        tampilkanBuku(daftarBuku);
        if (daftarBuku.isEmpty()) return;

        int nomor = bacaAngka("Nomor buku yang diubah (0 = batal): ", 0, daftarBuku.size(), input);
        if (nomor == 0) return;

        System.out.println("Masukkan data baru.");
        Buku baru = isiBuku(daftarBuku.get(nomor - 1), daftarBuku, input);
        if (baru == null) return;
        daftarBuku.set(nomor - 1, baru);
        System.out.println("Buku berhasil diubah.");
    }

    public static void hapusBuku(ArrayList<Buku> daftarBuku, Scanner input) {
        tampilkanBuku(daftarBuku);
        if (daftarBuku.isEmpty()) return;

        int nomor = bacaAngka("Nomor buku yang dihapus (0 = batal): ", 0, daftarBuku.size(), input);
        if (nomor == 0) return;

        String yakin = bacaTeks("Yakin hapus? (y/n): ", input);
        if (yakin.equalsIgnoreCase("y")) {
            Buku dihapus = daftarBuku.remove(nomor - 1);
            System.out.println("Dihapus: " + dihapus.getTitle());
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    // ---- Helper Methods (now accept Scanner as parameter) ----

    static Buku isiBuku(Buku lama, ArrayList<Buku> daftarBuku, Scanner input) {
        String title = bacaTeks("title: ", input);
        List<String> authors = bacaDaftar("authors (pisahkan dengan ;): ", input);
        String publisher = bacaTeks("publisher: ", input);
        int year = bacaTahun(input);
        Integer pages = bacaPages(input);
        String isbn13 = bacaIsbn("isbn13 (Enter jika tidak ada): ", "[0-9]{13}", input);
        String isbn10 = bacaIsbn("isbn10 (Enter jika tidak ada): ", "[0-9]{9}[0-9X]", input);
        List<String> categories = bacaDaftar("categories (pisahkan dengan ;): ", input);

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

    static String bacaTeks(String pesan, Scanner input) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();
            if (!teks.isEmpty()) return teks;
            System.out.println("Input tidak boleh kosong.");
        }
    }

    static int bacaAngka(String pesan, int min, int max, Scanner input) {
        while (true) {
            try {
                int angka = Integer.parseInt(bacaTeks(pesan, input));
                if (angka >= min && angka <= max) return angka;
                System.out.println("Angka harus antara " + min + " dan " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    static int bacaTahun(Scanner input) {
        return bacaAngka("year: ", 1, Year.now().getValue(), input);
    }

    // Boleh kosong (null) sesuai tipe Integer di class Buku
    static Integer bacaPages(Scanner input) {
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
    static String bacaIsbn(String pesan, String pola, Scanner input) {
        while (true) {
            System.out.print(pesan);
            String isbn = input.nextLine().trim().replace("-", "").toUpperCase();
            if (isbn.isEmpty()) return null;
            if (isbn.matches(pola)) return isbn;
            System.out.println("Format ISBN salah.");
        }
    }

    static List<String> bacaDaftar(String pesan, Scanner input) {
        while (true) {
            List<String> hasil = Arrays.stream(bacaTeks(pesan, input).split(";"))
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