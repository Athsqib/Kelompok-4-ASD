import java.time.Year;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;



class Buku {
    private String title;
    private String authors;
    private int year;
    private String publisher;
    private int pages;
    private String isbn13;
    private String isbn10;
    private String categories;

    public Buku(String title, String authors, int year,
                String publisher, int pages, String isbn13, String isbn10, String categories) {
        this.title = title;
        this.authors = authors;
        this.year = year;
        this.publisher = publisher;
        this.pages = pages;
        this.isbn13 = isbn13;
        this.isbn10 = isbn10;
        this.categories = categories;
    }

    public String gettitle() { return title; }
    public String getauthors() { return authors; }
    public int getyear() { return year; }
    public String getpublisher() { return publisher; }
    public int getpages() { return pages; }
    public String getisbn13() { return isbn13; }
    public String getisbn10() { return isbn10; }
    public String getcategories() { return categories; }

    public void settitle(String title) { this.title = title; }
    public void setauthors(String authors) { this.authors = authors; }
    public void setyear(int year) { this.year = year; }
    public void setpublisher(String publisher) { this.publisher = publisher; }
    public void setpages(int pages) { this.pages = pages; }
    public void setisbn13(String isbn13) { this.isbn13 = isbn13; }
    public void setisbn10(String isbn10) { this.isbn10 = isbn10; }
    public void setcategories(String categories) { this.categories = categories; }

    @Override
    public String toString() {
        return title + " - " + authors + " (" + year + ")"
                + "\n   publisher : " + publisher
                + "\n   pages     : " + pages
                + "\n   isbn13    : " + isbn13
                + "\n   isbn10    : " + isbn10
                + "\n   categories: " + categories;
    }
}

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
        String title = bacaTeks("title: ");
        String authors = bacaTeks("authors: ");
        int tahun = bacaTahun();
        String publisher = bacaTeks("publisher: ");
        int pages = bacaPages();
        String isbn13 = bacaIsbn13();
        String isbn10 = bacaIsbn10();
        String categories = bacaTeks("categories: ");
        daftarBuku.add(new Buku(title, authors, tahun, publisher, pages, isbn13, isbn10, categories));
        System.out.println("Buku berhasil ditambahkan.");
    }

    static void tampilkanBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada buku.");
            return;
        }
        for (int i = 0; i < daftarBuku.size(); i++) {
            System.out.println((i + 1) + ". " + daftarBuku.get(i));
        }
    }

    static void ubahBuku() {
        tampilkanBuku();
        if (daftarBuku.isEmpty()) return;

        int nomor = bacaAngka("Nomor buku yang diubah (0 = batal): ", 0, daftarBuku.size());
        if (nomor == 0) return;

        Buku buku = daftarBuku.get(nomor - 1);
        buku.settitle(bacaTeks("title baru: "));
        buku.setauthors(bacaTeks("authors baru: "));
        buku.setyear(bacaTahun());
        buku.setpublisher(bacaTeks("publisher baru: "));
        buku.setpages(bacaPages());
        buku.setisbn13(bacaIsbn13());
        buku.setisbn10(bacaIsbn10());
        buku.setcategories(bacaTeks("categories baru: "));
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
            System.out.println("Dihapus: " + dihapus.gettitle());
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

    static int bacaPages() {
        return bacaAngka("pages: ", 1, Integer.MAX_VALUE);
    }

    // ISBN disimpan sebagai teks agar angka 0 di depan tidak hilang
    static String bacaIsbn13() {
        while (true) {
            String isbn = bacaTeks("isbn13: ").replace("-", "");
            if (isbn.matches("[0-9]{13}")) return isbn;
            System.out.println("ISBN-13 harus 13 digit angka.");
        }
    }

    static String bacaIsbn10() {
        while (true) {
            String isbn = bacaTeks("isbn10: ").replace("-", "").toUpperCase();
            if (isbn.matches("[0-9]{9}[0-9X]")) return isbn;
            System.out.println("ISBN-10 harus 9 digit diikuti 1 digit atau X.");
        }
    }
}
