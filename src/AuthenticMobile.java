public class AuthenticMobile extends Mobile {
    private int warrantyTime;
    private String warrantyScope;

    public AuthenticMobile(int id, String name, double price, int quantity, String manufacturer, int warrantyTime, String warrantyScope) {
        super(id, name, price, quantity, manufacturer);
        this.warrantyTime = warrantyTime;
        this.warrantyScope = warrantyScope;
    }

    @Override
    public String toCSV() {
        return String.join(",", String.valueOf(id), name, String.valueOf(price),
                String.valueOf(quantity), manufacturer, String.valueOf(warrantyTime), warrantyScope, "Authentic");
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Ten: %s | Gia: %.0f | SL: %d | NSX: %s | BH: %d ngay | Pham vi: %s",
                id, name, price, quantity, manufacturer, warrantyTime, warrantyScope);
    }
}