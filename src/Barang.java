public class Barang {
    String nama;
    int jumlahStok;
    int harga;

    public Barang(String nama, int jumlahStok, int harga) {
        this.nama = nama;
        this.jumlahStok = jumlahStok;
        this.harga = harga;
    }

    public void tampilkanBarang(){
        System.out.println("Nama: " + nama + ", Jumlah Stok: " + jumlahStok + ", Harga: " + harga);
    }

}
