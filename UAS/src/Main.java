import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Buku> daftarBuku = new ArrayList<>();

        daftarBuku.add(buatBuku(
            "Laskar Pelangi",
            Arrays.asList("Andrea Hirata"),
            "Bentang Pustaka",
            2005,
            529,
            null,
            null,
            Arrays.asList("Fiksi", "Novel")
        ));

        daftarBuku.add(buatBuku(
            "Atomic Habits",
            Arrays.asList("James Clear"),
            "Avery",
            2018,
            320,
            "9780735211292",
            null,
            Arrays.asList("Pengembangan Diri")
        ));

        daftarBuku.add(buatBuku(
            "Clean Code",
            Arrays.asList("Robert C. Martin"),
            "Prentice Hall",
            2008,
            464,
            null,
            "0132350882",
            Arrays.asList("Teknologi", "Pemrograman")
        ));

        MenuUI.jalankan(daftarBuku, input);

        input.close();
    }

    private static Buku buatBuku(
        String title,
        List<String> authors,
        String publisher,
        int year,
        Integer pages,
        String isbn13,
        String isbn10,
        List<String> categories
    ) {
        List<String> amanAuthors = (authors == null) ? Collections.emptyList() : authors;
        List<String> amanCategories = (categories == null) ? Collections.emptyList() : categories;
        String key = Buku.buildKey(title, amanAuthors, publisher, year, isbn13, isbn10);
        String id = Buku.generateId(key);
        return new Buku(id, title, amanAuthors, publisher, year, pages, isbn13, isbn10, amanCategories);
    }
}
