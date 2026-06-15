import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();

        int pilih;
        do {
            System.out.println("\n===== SISTEM MANAJEMEN RESTORAN =====");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Tambah Pesanan");
            System.out.println("4. Hitung Total");
            System.out.println("5. Simpan Struk");
            System.out.println("6. Keluar");
            System.out.print("Pilin menu : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1 :
                    System.out.println("\n1. Makanan");
                    System.out.println("2. Minuman");
                    System.out.println("3. Diskon");
                    System.out.print("Pilih jenis menu : ");
                    int jenis = input.nextInt();
                    input.nextLine();
                    if (jenis == 1) {
                        System.out.print("Nama makan : ");
                        String nama = input.nextLine();
                        System.out.print("Harga : ");
                        double harga = input.nextDouble();
                        input.nextLine();
                        System.out.print("Jenis makanan : ");
                        String jenisMakanan = input.nextLine();
                        menu.tambahMenu(new Makanan(nama, harga, jenisMakanan));
                        System.out.println("Makanan berhasil ditambahkan.");
                    } else if (jenis == 2) {
                        System.out.print("Nama minuman : ");
                        String nama = input.nextLine();
                        System.out.print("Harga : ");
                        double harga = input.nextDouble();
                        input.nextLine();
                        System.out.print("Jenis minuman : ");
                        String jenisMinuman = input.nextLine();
                        menu.tambahMenu(new Minuman(nama, harga, jenisMinuman));
                        System.out.println("Minuman berhasil ditambahkan.");
                    } else if (jenis == 3) {
                        System.out.print("Nama diskon : ");
                        String nama = input.nextLine();
                        System.out.print("Persentase diskon : ");
                        double diskon = input.nextDouble();
                        menu.tambahMenu(new Diskon(nama, diskon));
                        System.out.println("Diskon berhasil ditambahkan.");
                    } else {
                        System.out.println("Pilihan tidak valid");
                    }
                    break;
                    case 2:

                    System.out.println("\n===== DAFTAR MENU =====");
                    menu.tampilkanMenu();
                    break;

                    case 3:
                        try {
                            System.out.println("\n===== PILIH MENU =====");
                            menu.tampilkanMenu();
                            System.out.print("Masukkan nomor menu : ");
                            int nomor = input.nextInt();
                            pesanan.tambahPesanan(menu.getMenu(nomor - 1));
                            System.out.println("Pesanan berhasil ditambahkan.");
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                        
                        case 4 :
                            System.out.println("\nTotal Pembayaran : Rp" + pesanan.hitungTotal());
                            break;

                            case 5:
                                FileStruk.simpanStruk(pesanan);
                                System.out.println("Struk berhasil disimpan ke file.");
                                break;

                                case 6:
                                    System.out.println("Terima kasih telah menggunakan program");
                                    break;
                                    default: 
                                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilih != 6);
        input.close();
    }
}
