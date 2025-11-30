import java.io.*;
import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    public void tampilkanSemuaMenu() {
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu kosong.");
        } else {
            for (int i = 0; i < daftarMenu.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarMenu.get(i).tampilMenu();
            }
        }
    }

    public void simpanMenuKeFile(String namaFile) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            for (MenuItem item : daftarMenu) {
                String line = "";
                if (item instanceof Makanan) {
                    line = "MAKANAN;" + item.getNama() + ";" + item.getHarga() + ";" + ((Makanan) item).getJenisMakanan();
                } else if (item instanceof Minuman) {
                    line = "MINUMAN;" + item.getNama() + ";" + item.getHarga() + ";" + ((Minuman) item).getJenisMinuman();
                } else if (item instanceof Diskon) {
                    line = "DISKON;" + item.getNama() + ";0;" + ((Diskon) item).getDiskon();
                }
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Data menu berhasil disimpan ke file.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }
    }

    public void muatMenuDariFile(String namaFile) {
        File file = new File(namaFile);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            daftarMenu.clear();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    String tipe = parts[0];
                    String nama = parts[1];
                    double harga = Double.parseDouble(parts[2]);
                    String infoKhusus = parts[3];

                    if (tipe.equals("MAKANAN")) {
                        daftarMenu.add(new Makanan(nama, harga, infoKhusus));
                    } else if (tipe.equals("MINUMAN")) {
                        daftarMenu.add(new Minuman(nama, harga, infoKhusus));
                    } else if (tipe.equals("DISKON")) {
                        daftarMenu.add(new Diskon(nama, Double.parseDouble(infoKhusus)));
                    }
                }
            }
            System.out.println("Data menu berhasil dimuat.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Terjadi kesalahan saat memuat file: " + e.getMessage());
        }
    }
}