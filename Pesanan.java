import java.util.ArrayList;
public class Pesanan {
    
    private ArrayList<MenuItem> daftarPesanan = new ArrayList<>();
    
    public void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
    }
    public double hitungTotal() {
        double total = 0;
        double diskon = 0;

        for (MenuItem item : daftarPesanan) {
            if (item instanceof Diskon) {
                diskon += ((Diskon) item).getDiskon();
            } else {
                total += item.getHarga();
            }
        }
        return total - (total * diskon / 100);
    }
    public ArrayList<MenuItem> getDaftarPesanan() {
        return daftarPesanan;
    }
}
