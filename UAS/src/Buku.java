import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Collectors;

public class Buku {
    // Bagian Athar
    private final String id;
    private final String title;
    private final List<String> authors;
    private final String publisher;
    private final int year;
    private final Integer pages;
    private final String isbn13;
    private final String isbn10;
    private final List<String> categories;

    public Buku(
        String id,
        String title,
        List<String> authors,
        String publisher,
        int year,
        Integer pages,
        String isbn13,
        String isbn10,
        List<String> categories
    ) {
        this.id = id;
        this.title = title;
        this.authors = (authors == null)
            ? Collections.emptyList()
            : Collections.unmodifiableList(new ArrayList<>(authors));
        this.publisher = publisher;
        this.year = year;
        this.pages = pages;
        this.isbn13 = isbn13;
        this.isbn10 = isbn10;
        this.categories = (categories == null)
            ? Collections.emptyList()
            : Collections.unmodifiableList(new ArrayList<>(categories));
    }

    // Bagian Hash, bisa dipakai buat validasi nanti untuk Razan
    public static String buildKey(
        String title,
        List<String> authors,
        String publisher,
        int year,
        String isbn13,
        String isbn10
    ) {
        if (isbn13 != null) {
            return "isbn13:" + isbn13;
        }
        if (isbn10 != null) {
            return "isbn10:" + isbn10;
        }
        String sortedAuthors = (authors == null)
            ? ""
            : authors.stream()
                .map(Buku::norm)
                .sorted()
                .collect(Collectors.joining("|"));
        return "book:" + norm(title) + "|" + sortedAuthors + "|" + norm(publisher) + "|" + year;
    }

    public static String generateId(String Key) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(Key.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(32);
            for (int i = 0; i < 16; i++) {
                hex.append(String.format("%02x", hashBytes[i]));
            }
            return "bk_" + hex;
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritma SHA-256 tidak tersedia.", e);
        }
    }

    public static String norm(String s) {
        if (s == null) {
            return "";
        }
        String normalized = Normalizer.normalize(s, Normalizer.Form.NFC)
            .toLowerCase(Locale.ROOT);
        // Dekomposisi ke NFD sementara agar tanda diakritik benar-benar terhapus
        normalized = Normalizer.normalize(normalized, Normalizer.Form.NFD)
            .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        normalized = normalized.replaceAll("[^\\p{L}\\p{N}]", " ");
        return normalized.trim().replaceAll("\\s+", " ");
    }

    // Getter untuk mendapatkan variabel dalam Class ini.
    public String getKey() {
        return buildKey(title, authors, publisher, year, isbn13, isbn10);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getAuthors() {
        return authors;
    }

    public String getPubliser() {
        return publisher;
    }

    public int getYear() {
        return year;
    }

    public Integer getPages() {
        return pages;
    }

    public String getIsbn13() {
        return isbn13;
    }

    public String getIsbn10() {
        return isbn10;
    }

    public List<String> getCategories() {
        return categories;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Buku other)) return false;
        return Objects.equals(this.id, other.id);
    }

    // Bagian UI, jadi bisa dipakai buat Shafira
    @Override
    public String toString() {
        String daftarPenulis = String.join("; ", authors);
        String tampilHalaman = (pages == null) ? "—" : String.valueOf(pages);
        return String.format(
            "%-30s | %-22s | %d | %5s",
            potongTeks(title, 30),
            potongTeks(daftarPenulis, 22),
            year,
            tampilHalaman
        );
    }

    private static String potongTeks(String teks, int max) {
        if (teks == null) return "";
        if (teks.length() <= max) return teks;
        return teks.substring(0, max - 3) + "...";
    }
}

