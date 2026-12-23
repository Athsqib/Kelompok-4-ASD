import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class SearchBuku {
/**
 * Implementasi Interpolation Search untuk mencari buku berdasarkan tahun terbit.
 *
 * Prasyarat: data harus berada dalam urutan menaik berdasarkan tahun.
 * Kelas ini membuat salinan dataset dan mengurutkannya satu kali di constructor.
 */
public final class InterpolationSearchBuku {
    private final List<Buku> dataTerurut;

    /**
     * Menerima dataset buku, menyalinnya, lalu mengurutkan berdasarkan tahun terbit.
     * Dataset asli tidak diubah.
     */
    public InterpolationSearchBuku(List<Buku> dataset) {
        Objects.requireNonNull(dataset, "Dataset buku tidak boleh null.");

        List<Buku> salinan = new ArrayList<>(dataset);
        for (Buku buku : salinan) {
            Objects.requireNonNull(buku, "Dataset tidak boleh berisi objek Buku null.");
        }

        // Tahun menjadi kunci utama. Judul hanya menjadi pengurut tambahan
        // agar urutan hasil untuk tahun yang sama konsisten.
        salinan.sort(
            Comparator.comparingInt(Buku::getYear)
                .thenComparing(Buku::getTitle,
                    Comparator.nullsFirst(String.CASE_INSENSITIVE_ORDER))
        );

        this.dataTerurut = Collections.unmodifiableList(salinan);
    }

    /**
     * Mencari seluruh buku yang memiliki tahun terbit tertentu.
     * Mengembalikan list kosong apabila tahun tidak ditemukan.
     */
    public List<Buku> cariBerdasarkanTahun(int tahunDicari) {
        int indeksDitemukan = interpolationSearchIndex(tahunDicari);

        if (indeksDitemukan == -1) {
            return Collections.emptyList();
        }

        // Interpolation Search dapat menemukan salah satu dari beberapa data
        // dengan kunci sama. Perluas ke kiri dan kanan agar semua hasil diperoleh.
        int indeksAwal = indeksDitemukan;
        while (indeksAwal > 0
                && dataTerurut.get(indeksAwal - 1).getYear() == tahunDicari) {
            indeksAwal--;
        }

        int indeksAkhir = indeksDitemukan;
        while (indeksAkhir < dataTerurut.size() - 1
                && dataTerurut.get(indeksAkhir + 1).getYear() == tahunDicari) {
            indeksAkhir++;
        }

        return Collections.unmodifiableList(
            new ArrayList<>(dataTerurut.subList(indeksAwal, indeksAkhir + 1))
        );
    }

    /**
     * Inti algoritme Interpolation Search.
     * Rumus posisi:
     * posisi = low + ((target - data[low]) * (high - low))
     *                  / (data[high] - data[low])
     */
    private int interpolationSearchIndex(int target) {
        int low = 0;
        int high = dataTerurut.size() - 1;

        while (low <= high) {
            int nilaiLow = dataTerurut.get(low).getYear();
            int nilaiHigh = dataTerurut.get(high).getYear();

            // Target berada di luar rentang nilai yang sedang diperiksa.
            if (target < nilaiLow || target > nilaiHigh) {
                return -1;
            }

            // Hindari pembagian dengan nol jika semua nilai dalam rentang sama.
            if (nilaiLow == nilaiHigh) {
                return (nilaiLow == target) ? low : -1;
            }

            // Gunakan long agar perkalian tidak mudah mengalami integer overflow.
            long pembilang = ((long) target - nilaiLow) * (high - low);
            long penyebut = (long) nilaiHigh - nilaiLow;
            int pos = low + (int) (pembilang / penyebut);

            int nilaiPos = dataTerurut.get(pos).getYear();

            if (nilaiPos == target) {
                return pos;
            } else if (nilaiPos < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        return -1;
    }

    /** Mengambil data yang sudah terurut untuk keperluan tampilan/debugging. */
    public List<Buku> getDataTerurut() {
        return dataTerurut;
    }
}

}
