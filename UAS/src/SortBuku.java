import java.util.Comparator;
import java.util.List;

public class SortBuku {
    // Bagian Andini

    // Aturan urut judul A-Z (huruf besar/kecil dianggap sama)
    public static final Comparator<Buku> URUT_JUDUL =
        (a, b) -> judul(a).compareToIgnoreCase(judul(b));

    // Judul yang null dianggap teks kosong supaya tidak NullPointerException
    private static String judul(Buku buku) {
        return buku.getTitle() == null ? "" : buku.getTitle();
    }

    // Aturan urut tahun lama ke baru; kalau tahunnya sama, lihat judul
    public static final Comparator<Buku> URUT_TAHUN = (a, b) -> {
        int hasil = Integer.compare(a.getYear(), b.getYear());
        if (hasil != 0) return hasil;
        return URUT_JUDUL.compare(a, b);
    };

    public static void urutkanJudul(List<Buku> daftarBuku) {
        bubbleSort(daftarBuku, URUT_JUDUL);
    }

    public static void urutkanTahun(List<Buku> daftarBuku) {
        bubbleSort(daftarBuku, URUT_TAHUN);
    }

    // Bubble Sort: bandingkan dua buku bersebelahan, tukar kalau salah urutan
    public static void bubbleSort(List<Buku> daftar, Comparator<Buku> aturan) {
        if (daftar == null || aturan == null) return; // tidak ada yang bisa diurutkan
        Comparator<Buku> aman = Comparator.nullsLast(aturan); // elemen null ditaruh di akhir

        for (int putaran = 0; putaran < daftar.size() - 1; putaran++) {
            boolean adaTukar = false;
            for (int i = 0; i < daftar.size() - 1 - putaran; i++) {
                if (aman.compare(daftar.get(i), daftar.get(i + 1)) > 0) {
                    Buku sementara = daftar.get(i);
                    daftar.set(i, daftar.get(i + 1));
                    daftar.set(i + 1, sementara);
                    adaTukar = true;
                }
            }
            if (!adaTukar) break; // tidak ada yang ditukar berarti sudah urut
        }
    }
}
