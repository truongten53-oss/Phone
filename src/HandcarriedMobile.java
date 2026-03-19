public class HandcarriedMobile extends Mobile {
    private String country;
    private String status;

    public HandcarriedMobile(int id, String name, double price, int quantity, String manufacturer, String country, String status) {
        super(id, name, price, quantity, manufacturer);
        this.country = country;
        this.status = status;
    }

    @Override
    public String toCSV() {
        return String.join(",", String.valueOf(id), name, String.valueOf(price),
                String.valueOf(quantity), manufacturer, country, status, "Handcarried");
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Ten: %s | Gia: %.0f | SL: %d | NSX: %s | Quoc gia: %s | TT: %s",
                id, name, price, quantity, manufacturer, country, status);
    }
}