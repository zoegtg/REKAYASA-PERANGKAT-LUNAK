package rpllk2;
import java.util.ArrayList;
import java.util.Scanner;


  class Barang {
    private String kodeBarang;
    private String namaBarang;
    private double hargaBarang;

    public Barang(String kodeBarang, String namaBarang, double hargaBarang) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.hargaBarang = hargaBarang;
    }

    public String getKode() {
        return kodeBarang;
    }

    public String getNama() {
        return namaBarang;
    }

    public double getHarga() {
        return hargaBarang;
    }

    @Override
    public String toString() {
        return kodeBarang + " - " + namaBarang + " (Rp " + hargaBarang + ")";
    }
}

class ItemTransaksi {
    private Barang barang;
    private int jumlah;

    public ItemTransaksi(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
    }

    public double getSubtotal() {
        return barang.getHarga() * jumlah;
    }

    public Barang getBarang() {
        return barang;
    }

    public int getJumlah() {
        return jumlah;
    }

    @Override
    public String toString() {
        return barang.getNama() + " x" + jumlah + " = Rp " + getSubtotal();
    }
}


class Transaksi {
    private ArrayList<Barang> daftarBarang = new ArrayList<>();
    private ArrayList<ItemTransaksi> keranjang = new ArrayList<>();

  
    public void tambahBarangToko(Barang b) {
        daftarBarang.add(b);
    }

  
    public void tampilkanDaftarBarang() {
        System.out.println("\n=== Daftar Barang di Toko ===");
        for (Barang b : daftarBarang) {
            System.out.println(b);
        }
    }

   
    public Barang cariBarang(String kataKunci) {
        for (Barang b : daftarBarang) {
            if (b.getNama().equalsIgnoreCase(kataKunci) || b.getKode().equalsIgnoreCase(kataKunci)) {
                return b;
            }
        }
        return null;
    }

    public void tambahKeKeranjang(Barang b, int jumlah) {
        keranjang.add(new ItemTransaksi(b, jumlah));
    }

   
    public double hitungTotal() {
        double total = 0;
        for (ItemTransaksi item : keranjang) {
            total += item.getSubtotal();
        }
        return total;
    }

    
    public void cetakStruk() {
        System.out.println("\n========== STRUK BELANJA ==========");
        for (ItemTransaksi item : keranjang) {
            System.out.println(item);
        }
        System.out.println("-----------------------------------");
        System.out.println("Total Belanja : Rp " + hitungTotal());
        System.out.println("===================================");
    }
}


public class RplLK2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Transaksi transaksi = new Transaksi();

   
        transaksi.tambahBarangToko(new Barang("B001", "Roti", 8000));
        transaksi.tambahBarangToko(new Barang("B002", "Susu", 15000));
        transaksi.tambahBarangToko(new Barang("B003", "Kopi", 12000));
        transaksi.tambahBarangToko(new Barang("B004", "Gula", 10000));
        transaksi.tambahBarangToko(new Barang("B005", "Teh", 7000));

        System.out.println("=== SISTEM KASIR TOKO SEDERHANA ===");
        transaksi.tampilkanDaftarBarang();

        
        String lanjut;
        do {
            System.out.print("\nMasukkan nama/kode barang: ");
            String cari = input.nextLine();
            Barang hasil = transaksi.cariBarang(cari);

            if (hasil != null) {
                System.out.print("Masukkan jumlah beli: ");
                int jumlah = input.nextInt();
                input.nextLine(); 
                transaksi.tambahKeKeranjang(hasil, jumlah);
                System.out.println("Barang ditambahkan ke keranjang!");
            } else {
                System.out.println("Barang tidak ditemukan!");
            }

            System.out.print("Apakah ingin menambah barang lain? (y/n): ");
            lanjut = input.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

        
        transaksi.cetakStruk();

        input.close();
    }
}