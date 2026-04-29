import java.util.Scanner;

public class Main {
    private Scanner scanner;
    private buyManager buyManager;

    public Main() {
        this.scanner = new Scanner(System.in);
        this.buyManager = new buyManager();
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.jalankanAplikasi();
    }

    public void jalankanAplikasi() {
        Customer customer = new Customer("C001", "Jl. Mawar No 10", 50000.0, "Andi", "andi123", "pass123");
        buyManager.addUser(customer);

        System.out.println("=== APLIKASI SAYUR FRESH ===");
        System.out.println(customer.getWelcomeMessage());
        System.out.println("Saldo E-Wallet saat ini: Rp " + customer.getSaldoEWallet());
        System.out.println("----------------------------------");

        System.out.print("Masukkan total harga pesanan: Rp ");
        int hargaPesanan = scanner.nextInt();
        scanner.nextLine(); 
        buyManager.setHargaTotal(hargaPesanan);

        System.out.println("\nPilih Metode Pembayaran:");
        System.out.println("1. EWallet");
        System.out.println("2. COD");
        System.out.println("3. QRIS");
        System.out.print("Masukkan pilihan (1/2/3): ");
        String pilihan = scanner.nextLine();

        String tipeBayar = "";
        
        // Switch pertama: Menentukan tipe pembayaran berdasarkan input angka
        while (true) {
        switch (pilihan) {
            case "1":
                tipeBayar = "EWallet";
                break;
            case "2":
                tipeBayar = "COD";
                break;
            case "3":
                tipeBayar = "QRIS";
                break;
            default:
                System.out.println("\n[ERROR] Pilihan tidak valid. Transaksi dibatalkan.");
                scanner.close();
                return;
        }

        System.out.println("\nMemproses pembayaran menggunakan " + tipeBayar + "...");
        boolean statusPembayaran = buyManager.prosesBayar(hargaPesanan, tipeBayar);

        System.out.println("----------------------------------");
        
        // Switch kedua: Mengatur output pesan
        if (statusPembayaran) {
            switch (tipeBayar) {
                case "EWallet":
                    System.out.println("[SUKSES] Transaksi Berhasil! Saldo E-Wallet telah dipotong.");
                    System.out.println("Sisa Saldo E-Wallet Anda: Rp " + customer.getSaldoEWallet());
                    break;
                case "COD":
                    System.out.println("[SUKSES] Pesanan diproses. Silakan siapkan uang tunai Rp " + hargaPesanan + " saat kurir tiba.");
                    break;
                case "QRIS":
                    System.out.println("[SUKSES] Transaksi dicatat. Silakan scan kode QRIS melalui aplikasi M-Banking Anda untuk membayar Rp " + hargaPesanan + ".");
                    break;
            }
        } else {
            switch (tipeBayar) {
                case "EWallet":
                    System.out.println("[GAGAL] Transaksi ditolak! Saldo E-Wallet Anda tidak mencukupi untuk membayar Rp " + hargaPesanan + ".");
                    break;
                default:
                    System.out.println("[GAGAL] Terjadi kesalahan pada sistem pembayaran.");
                    break;
            }
        }

        scanner.close();
    }
}