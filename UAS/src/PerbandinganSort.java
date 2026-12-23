import java.util.*;

public class PerbandinganSort {
    public static void main(String[] args) {
        System.out.printf("%-7s | %-12s | %-12s | %-10s | %-10s%n",
            "n", "Java (cmp)", "Bubble (cmp)", "Java (ms)", "Bubble (ms)");
        for (int n : new int[] {10, 100, 1000, 5000}) {
            Random acak = new Random(42);
            List<Buku> data = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                data.add(new Buku("id" + i, "Buku " + acak.nextInt(100000), null,
                    "Penerbit", 1950 + acak.nextInt(77), null, null, null, null));
            }
            long[] bawaan = ukur(data, true);
            long[] bubble = ukur(data, false);
            System.out.printf("%-7d | %-12d | %-12d | %-10.3f | %-10.3f%n",
                n, bawaan[0], bubble[0], bawaan[1] / 1e6, bubble[1] / 1e6);
        }
    }

    // Mengembalikan {jumlah perbandingan, waktu dalam nanodetik}
    private static long[] ukur(List<Buku> asli, boolean pakaiBawaan) {
        List<Buku> salinan = new ArrayList<>(asli);
        long[] hitung = {0};
        Comparator<Buku> c = (a, b) -> {
            hitung[0]++;
            return SortBuku.URUT_JUDUL.compare(a, b);
        };
        long mulai = System.nanoTime();
        if (pakaiBawaan) salinan.sort(c); // sorting bawaan Java (TimSort)
        else SortBuku.bubbleSort(salinan, c);
        return new long[] {hitung[0], System.nanoTime() - mulai};
    }
}
