import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Buku> daftarBuku = new ArrayList<>();

        MenuUI.jalankan(daftarBuku, input);

        input.close();
    }
}
