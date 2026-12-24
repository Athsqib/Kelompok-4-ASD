import java.util.ArrayList;
import java.util.List;

public class LinearSearch {

    public static List<Buku> linearSearch(
        List<Buku> daftarBuku,
        int pilihanPencarian,
        String kataKunci
    ) {
        List<Buku> hasil = new ArrayList<>();
        String kunci = Buku.norm(kataKunci);

        if (daftarBuku == null || kunci.isEmpty()) {
            return hasil;
        }

        // Linear Search: periksa setiap elemen satu per satu dari awal.
        for (int i = 0; i < daftarBuku.size(); i++) {
            Buku buku = daftarBuku.get(i);

            if (buku != null && cocokDenganKunci(buku, pilihanPencarian, kunci)) {
                hasil.add(buku);
            }
        }

        return hasil;
    }

    /** Memeriksa apakah satu objek Buku cocok dengan kata kunci. */
    private static boolean cocokDenganKunci(
        Buku buku,
        int pilihanPencarian,
        String kunci
    ) {
        switch (pilihanPencarian) {
            case 1: // ID: pencocokan tepat
                return Buku.norm(buku.getId()).equals(kunci);

            case 2: // Judul: pencocokan sebagian
                return Buku.norm(buku.getTitle()).contains(kunci);

            case 3: // Penulis: pencocokan sebagian
                for (String penulis : buku.getAuthors()) {
                    if (Buku.norm(penulis).contains(kunci)) {
                        return true;
                    }
                }
                return false;

            case 4: // Penerbit: pencocokan sebagian
                return Buku.norm(buku.getPubliser()).contains(kunci);

            case 5: // ISBN 10 atau ISBN 13: pencocokan tepat
                return Buku.norm(buku.getIsbn13()).equals(kunci)
                    || Buku.norm(buku.getIsbn10()).equals(kunci);

            case 6: // Kategori: pencocokan sebagian
                for (String kategori : buku.getCategories()) {
                    if (Buku.norm(kategori).contains(kunci)) {
                        return true;
                    }
                }
                return false;

            default:
                return false;
        }
    }
}
