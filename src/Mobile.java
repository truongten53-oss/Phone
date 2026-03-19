public abstract class Mobile {
    protected int id;
    protected String name;
    protected double price;
    protected int quantity;
    protected String manufacturer;

    public Mobile(int id, String name, double price, int quantity, String manufacturer) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.manufacturer = manufacturer;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public abstract String toCSV(); // Để ghi file
    @Override
    public abstract String toString(); // Để hiển thị danh sách
}