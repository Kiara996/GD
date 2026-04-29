public class Customer extends User {
    private String id;
    private String alamat;
    private double saldoEWallet;

    public Customer(String id, String alamat, double saldoEWallet, String name, String username, String password) {
        super(name, username, password);
        this.id = id;
        this.alamat = alamat;
        this.saldoEWallet = saldoEWallet;
    }

    @Override
    public String getWelcomeMessage() {
        return "Halo " + getName() + ", selamat berbelanja sayur segar!";
    }

    public double getSaldoEWallet() {
        return saldoEWallet;
    }

    public void setSaldoEWallet(double saldoEWallet) {
        this.saldoEWallet = saldoEWallet;
    }
}