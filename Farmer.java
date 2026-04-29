public class Farmer extends User {
    private String id;
    private String alamat;

    public Farmer(String id, String alamat, String name, String username, String password) {
        super(name, username, password);
        this.id = id;
        this.alamat = alamat;
    }

    @Override
    public String getWelcomeMessage() {
        return "Selamat datang Petani, " + getName() + ". Semoga panen hari ini lancar!";
    }
}