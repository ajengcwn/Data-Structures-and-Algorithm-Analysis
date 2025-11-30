import java.util.Scanner;

public class Main {

    // Method untuk menampilkan semua barang
    static void tampilkanInventaris(Barang[] inventaris) {
        System.out.println("\nInventaris Toko:");
        for (int i = 0; i < inventaris.length; i++) {
            if (inventaris[i] != null) {
                System.out.print((i + 1) + ". ");
                inventaris[i].tampilkanBarang();
            }
        }
        System.out.println();
    }

    // Method untuk mengupdate stok
    static void updateStok(Barang[] inventaris, String nama, int stokBaru) {

        for (Barang b : inventaris) {
            if (b != null && b.nama.equalsIgnoreCase(nama)) {
                b.jumlahStok = stokBaru;
                System.out.println("\nStok berhasil diupdate!");
                return;
            }
        }
    }

    // Method untuk mencari barang
    static void cariBarang(Barang[] inventaris, String nama) {

        if (!checkBarang(inventaris, nama)) {
            System.out.println("\nBarang tidak ditemukan!");
            return;
        }

        for (Barang b : inventaris) {
            if (b != null && b.nama.equalsIgnoreCase(nama)) {
                System.out.println("\nHasil pencarian:");
                b.tampilkanBarang();
                return;
            }
        }
    }

    // Method untuk check barang
    static boolean checkBarang(Barang[] inventaris, String nama) {
        for (Barang b : inventaris) {
            if (b != null && b.nama.equalsIgnoreCase(nama)) {
                return true;  // ditemukan
            }
        }
        return false;  // tidak ditemukan
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array untuk menyimpan barang dengan kapasitas 10
        Barang[] inventaris = new Barang[10];

        // Menambahkan minimal 3 barang ke array
        inventaris[0] = new Barang("Pensil", 50, 200);
        inventaris[1] = new Barang("Buku", 30, 15000);
        inventaris[2] = new Barang("Penghapus", 20, 500);

        // Tampilkan inventaris awal
        tampilkanInventaris(inventaris);

        // Update Stok
        System.out.print("Masukkan nama barang yang ingin diupdate: ");
        String namaUpdate = input.nextLine();

        if (!checkBarang(inventaris, namaUpdate)) {
            System.out.println("Barang tidak ditemukan! Tidak bisa update.");
        } else {
            System.out.print("Masukkan jumlah stok baru: ");
            int stokBaru = input.nextInt();
            input.nextLine();

            updateStok(inventaris, namaUpdate, stokBaru);
        }

        // Tampilkan inventaris setelah update
        tampilkanInventaris(inventaris);

        // Cari Barang
        System.out.print("Masukkan nama barang yang dicari: ");
        String namaCari = input.nextLine();

        cariBarang(inventaris, namaCari);
    }
}