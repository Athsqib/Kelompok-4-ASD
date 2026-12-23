import java.time.Year;
import java.util.ArrayList;
import java.util.Scanner;

class Buku {
    private String judul;
    private String penulis;
    private int tahunTerbit;

    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public int getTahunTerbit() { return tahunTerbit; }

    public void setJudul(String judul) { this.judul = judul; }
    public void setPenulis(String penulis) { this.penulis = penulis; }
    public void setTahunTerbit(int tahunTerbit) { this.tahunTerbit = tahunTerbit; }

    @Override
    public String toString() {
        return judul + " - " + penulis + " (" + tahunTerbit + ")";
    }
}

public class crud {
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
        String judul = bacaTeks("Judul: ");
        String penulis = bacaTeks("Penulis: ");
        int tahun = bacaTahun();
        daftarBuku.add(new Buku(judul, penulis, tahun));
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
        buku.setJudul(bacaTeks("Judul baru: "));
        buku.setPenulis(bacaTeks("Penulis baru: "));
        buku.setTahunTerbit(bacaTahun());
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
            System.out.println("Dihapus: " + dihapus.getJudul());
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
        return bacaAngka("Tahun terbit: ", 1, Year.now().getValue());
    }
}
