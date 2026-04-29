import java.util.ArrayList;
import java.util.List;

public class buyManager implements PaymentMethod {
    private List<User> users;
    private int hargaTotal;

    public buyManager() {
        this.users = new ArrayList<>();
        this.hargaTotal = 0;
    }

    public void addUser(User user) {
        this.users.add(user);
    }

    public void setHargaTotal(int harga) {
        this.hargaTotal = harga;
    }

    private Customer getActiveCustomer() {
        for (User user : users) {
            if (user instanceof Customer) {
                return (Customer) user; 
            }
        }
        return null;
    }

    private double getSaldoEWallet() {
        Customer customer = getActiveCustomer();
        if (customer != null) {
            return customer.getSaldoEWallet();
        }
        return 0.0;
    }

    private void kurangiSaldoEWallet(double nominal) {
        Customer customer = getActiveCustomer();
        if (customer != null) {
            customer.setSaldoEWallet(customer.getSaldoEWallet() - nominal);
        }
    }

    @Override
    public boolean prosesBayar(double harga, String tipe) {
        // Menggunakan switch dengan mengubah tipe menjadi huruf kapital
        switch (tipe.toUpperCase()) {
            case "EWALLET":
                if (getSaldoEWallet() >= harga) {
                    kurangiSaldoEWallet(harga);
                    return true;
                }
                return false;
            
            case "COD":
            case "QRIS":
                // Keduanya sama-sama mengembalikan true, sehingga digabung
                return true;
                
            default:
                return false; // Tipe pembayaran tidak valid
        }
    }
}