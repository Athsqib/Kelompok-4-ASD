import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class BinarySearch {

    private final List<Buku> dataTerurut;

    // Constructor: menerima dataset dan mengurutkannya
    public BinarySearchBuku(List<Buku> dataset) {

        if (dataset == null) {
            throw new IllegalArgumentException(
                "Dataset buku tidak boleh null."
            );
        }

        dataTerurut = new ArrayList<>(dataset);
        dataTerurut.removeIf(Objects::isNull);

        // Pengurutan berdasarkan judul secara ascending
        dataTerurut.sort(
            Comparator.comparing(
                buku -> Buku.norm(buku.getTitle())
            )
        );
    }

    // Mencari buku berdasarkan judul
    public List<Buku> cariBerdasarkanJudul(String judulDicari) {

        String target = Buku.norm(judulDicari);

        if (target.isEmpty() || dataTerurut.isEmpty()) {
            return Collections.emptyList();
        }

        int indeks = binarySearch(target);

        if (indeks == -1) {
            return Collections.emptyList();
        }

        // Mencari posisi awal jika terdapat judul duplikat
        int indeksAwal = indeks;

        while (indeksAwal > 0 &&
            Buku.norm(dataTerurut.get(indeksAwal - 1)
                .getTitle()).equals(target)) {

            indeksAwal--;
        }

        // Mengumpulkan semua buku dengan judul yang sama
        List<Buku> hasil = new ArrayList<>();

        for (int i = indeksAwal; i < dataTerurut.size(); i++) {

            String judulSaatIni =
                Buku.norm(dataTerurut.get(i).getTitle());

            if (!judulSaatIni.equals(target)) {
                break;
            }

            hasil.add(dataTerurut.get(i));
        }

        return Collections.unmodifiableList(hasil);
    }

    // Implementasi inti algoritma Binary Search
    private int binarySearch(String target) {

        int kiri = 0;
        int kanan = dataTerurut.size() - 1;

        while (kiri <= kanan) {

            // Menentukan indeks tengah
            int tengah = kiri + (kanan - kiri) / 2;

            String judulTengah =
                Buku.norm(dataTerurut.get(tengah).getTitle());

            int hasilBanding = judulTengah.compareTo(target);

            if (hasilBanding == 0) {

                // Data ditemukan
                return tengah;

            } else if (hasilBanding < 0) {

                // Pencarian dilanjutkan ke bagian kanan
                kiri = tengah + 1;

            } else {

                // Pencarian dilanjutkan ke bagian kiri
                kanan = tengah - 1;
            }
        }

        // Data tidak ditemukan
        return -1;
    }

    // Mendapatkan dataset yang sudah terurut
    public List<Buku> getDataTerurut() {
        return Collections.unmodifiableList(dataTerurut);
    }
}
