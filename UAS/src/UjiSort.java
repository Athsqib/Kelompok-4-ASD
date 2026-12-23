import java.util.ArrayList;
import java.util.List;

/** Program uji sementara untuk bagian sorting (screenshot laporan). */
public class UjiSort {
    public static void main(String[] args) {
        ArrayList<Buku> daftar = new ArrayList<>();
        daftar.add(buku("Struktur Data", "Rinaldi", 2016, 300, "Informatika"));
        daftar.add(buku("algoritma dasar", "Sinta", 2020, 180, "Algoritma"));
        daftar.add(buku("Basis Data", "Budi", 2016, 250, "Database"));
        daftar.add(buku("Pemrograman Java", "Andi", 2012, 410, "Pemrograman"));

        cetak("Sebelum diurutkan", daftar);
        SortBuku.urutkanJudul(daftar);
        cetak("Urut judul A-Z", daftar);
        SortBuku.urutkanTahun(daftar);
        cetak("Urut tahun terbit", daftar);

        ArrayList<Buku> kosong = new ArrayList<>();
        SortBuku.urutkanJudul(kosong);
        System.out.println("\nDaftar kosong diurutkan, jumlah data: " + kosong.size());

        SortBuku.urutkanJudul(null);
        daftar.add(null);
        daftar.add(buku(null, "Tanpa Judul", 2018, 100, "Uji"));
        SortBuku.urutkanJudul(daftar);
        cetak("Uji data null", daftar);
    }

    // Semua field Buku diisi; ISBN dikosongkan karena ini data uji
    private static Buku buku(String judul, String penulis, int tahun,
                             int halaman, String kategori) {
        List<String> penulisList = List.of(penulis);
        String penerbit = "Penerbit Uji";
        String id = Buku.generateId(
            Buku.buildKey(judul, penulisList, penerbit, tahun, null, null));
        return new Buku(id, judul, penulisList, penerbit, tahun, halaman,
                        null, null, List.of(kategori));
    }

    private static void cetak(String label, List<Buku> daftar) {
        System.out.println("\n== " + label + " ==");
        for (Buku b : daftar) System.out.println(b);
    }
}
