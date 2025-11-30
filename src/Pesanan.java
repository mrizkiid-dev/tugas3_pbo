import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Pesanan {
    private ArrayList<MenuItem> listPesanan;

    public Pesanan() {
        listPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        listPesanan.add(item);
        System.out.println(item.getNama() + " ditambahkan ke pesanan.");
    }

    public double hitungTotal() {
        double total = 0;
        double totalDiskon = 0;

        for (MenuItem item : listPesanan) {
            if (item instanceof Diskon) {
                totalDiskon += ((Diskon) item).getDiskon();
            } else {
                total += item.getHarga();
            }
        }

        double finalTotal = total - totalDiskon;
        return (finalTotal < 0) ? 0 : finalTotal;
    }

    public void cetakStruk() {
        System.out.println("\n=== STRUK PESANAN ===");
        for (MenuItem item : listPesanan) {
            if (item instanceof Diskon) {
                System.out.println("- " + item.getNama() + " (Potongan): -Rp" + ((Diskon)item).getDiskon());
            } else {
                System.out.println("- " + item.getNama() + ": Rp" + item.getHarga());
            }
        }
        System.out.println("---------------------");
        System.out.println("Total Bayar: Rp" + hitungTotal());
    }

    public void simpanStrukKeFile(String namaFile) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            writer.write("=== STRUK PESANAN ===");
            writer.newLine();
            for (MenuItem item : listPesanan) {
                if (item instanceof Diskon) {
                    writer.write("- " + item.getNama() + " (Potongan): -Rp" + ((Diskon)item).getDiskon());
                } else {
                    writer.write("- " + item.getNama() + ": Rp" + item.getHarga());
                }
                writer.newLine();
            }
            writer.write("---------------------");
            writer.newLine();
            writer.write("Total Bayar: Rp" + hitungTotal());
            System.out.println("Struk berhasil dicetak ke file: " + namaFile);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }
}