import java.util.ArrayList;
import java.util.List;

/** Program uji sementara untuk bagian sorting (screenshot laporan). */
public class UjiSort {
    public static void main(String[] args) {
        ArrayList<Buku> daftar = new ArrayList<>();
        daftar.add(buku("Struktur Data", "Rinaldi", 2016));
        daftar.add(buku("algoritma dasar", "Sinta", 2020));
        daftar.add(buku("Basis Data", "Budi", 2016));
        daftar.add(buku("Pemrograman Java", "Andi", 2012));

        cetak("Sebelum diurutkan", daftar);
        SortBuku.urutkanJudul(daftar);
        cetak("Urut judul A-Z", daftar);
        SortBuku.urutkanTahun(daftar);
        cetak("Urut tahun terbit", daftar);

        ArrayList<Buku> kosong = new ArrayList<>();
        SortBuku.urutkanJudul(kosong);
        System.out.println("\nDaftar kosong diurutkan, jumlah data: " + kosong.size());
    }

    private static Buku buku(String judul, String penulis, int tahun) {
        return new Buku(judul, judul, List.of(penulis), "Penerbit Uji", tahun,
                        null, null, null, null);
    }

    private static void cetak(String label, List<Buku> daftar) {
        System.out.println("\n== " + label + " ==");
        for (Buku b : daftar) System.out.println(b);
    }
}
