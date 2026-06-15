import java.io.*;
public class FileMenu {
    
    public static void simpanMenu(Menu menu) {
        try {
            BufferedWriter bw = new BufferedWriter( new FileWriter ( " menu.txt "));
            for (MenuItem item : menu.getDaftarMenu()) {
                bw.write(item.getNama() + "," + item.getHarga() + "," + item.getKategori());
                bw.newLine();
            } 
            bw.close();
        } catch (IOException e) {
            System.out.print("Gagal menyimpan menu");
        }

    }
}

