import java.util.Scanner;
import java.util.InputMismatchException;

void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Menu menuRestoran = new Menu();
    Pesanan pesananSaatIni = new Pesanan();

    // Muat data awal (jika ada file menu.txt)
    menuRestoran.muatMenuDariFile("menu.txt");

    boolean berjalan = true;

    while (berjalan) {
        System.out.println("\n=== MANAJEMEN RESTORAN ===");
        System.out.println("1. Tambah Item Menu Baru");
        System.out.println("2. Tampilkan Menu");
        System.out.println("3. Buat Pesanan");
        System.out.println("4. Cetak Struk & Simpan");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu: ");

        try {
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline

            switch (pilihan) {
                case 1: // Tambah Item
                    System.out.println("1. Makanan | 2. Minuman | 3. Diskon");
                    System.out.print("Pilih jenis: ");
                    int jenis = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nama Item: ");
                    String nama = scanner.nextLine();

                    if (jenis == 1) {
                        System.out.print("Harga: ");
                        double harga = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Jenis Makanan (cth: Gorengan): ");
                        String info = scanner.nextLine();
                        menuRestoran.tambahItem(new Makanan(nama, harga, info));
                    } else if (jenis == 2) {
                        System.out.print("Harga: ");
                        double harga = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Jenis Minuman (cth: Dingin): ");
                        String info = scanner.nextLine();
                        menuRestoran.tambahItem(new Minuman(nama, harga, info));
                    } else if (jenis == 3) {
                        System.out.print("Besar Potongan (Rp): ");
                        double pot = scanner.nextDouble();
                        menuRestoran.tambahItem(new Diskon(nama, pot));
                    }

                    // Auto-save menu setiap kali ada penambahan
                    menuRestoran.simpanMenuKeFile("menu.txt");
                    break;

                case 2: // Tampil Menu
                    menuRestoran.tampilkanSemuaMenu();
                    break;

                case 3: // Pesan
                    menuRestoran.tampilkanSemuaMenu();
                    System.out.print("Masukkan nomor menu yang dipesan (0 untuk selesai): ");
                    while (true) {
                        try {
                            int idx = scanner.nextInt();
                            if (idx == 0) break;

                            // Validasi index array (Exception Logic)
                            if (idx > 0 && idx <= menuRestoran.getDaftarMenu().size()) {
                                MenuItem itemDipesan = menuRestoran.getDaftarMenu().get(idx - 1);
                                pesananSaatIni.tambahPesanan(itemDipesan);
                            } else {
                                System.out.println("Menu tidak ditemukan!");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Masukkan angka yang valid.");
                            scanner.next(); // clear buffer
                        }
                    }
                    break;

                case 4: // Struk
                    pesananSaatIni.cetakStruk();
                    pesananSaatIni.simpanStrukKeFile("struk.txt");
                    // Reset pesanan untuk pelanggan berikutnya
                    pesananSaatIni = new Pesanan();
                    break;

                case 5: // Keluar
                    System.out.println("Terima kasih.");
                    berjalan = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Input harus berupa angka!");
            scanner.nextLine(); // Bersihkan buffer
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
    scanner.close();
}