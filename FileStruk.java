import java.io.*;
public class FileStruk {
    
    public static void simpanStruk( Pesanan pesanan) {
        try {
            BufferedWriter bw = new BufferedWriter( new FileWriter ("struk.txt"));
            for (MenuItem item : pesanan.getDaftarPesanan()) {
                bw.write(item.getNama() + " - Rp" + item.getHarga());
                bw.newLine();
            }
            bw.write("Total : Rp" + pesanan.hitungTotal());
            bw.close();
        }
        catch (IOException e) {
            System.out.print("Gagal menyimpan struk");
        }
    }
}
