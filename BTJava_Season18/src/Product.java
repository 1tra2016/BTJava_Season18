import java.time.LocalDate;

public class Product {
    private int id;
    private String name;
    private float price;
    private String title;
    private LocalDate created;
    private String catalog;
    private boolean status;

    // constructor + getter + setter
    public Product(String name, float price, String title,
                   LocalDate created, String catalog) {
        this.name = name;
        this.price = price;
        this.title = title;
        this.created = created;
        this.catalog = catalog;
    }

    public String getName() { return name; }
    public float getPrice() { return price; }
    public String getTitle() { return title; }
    public LocalDate getCreated() { return created; }
    public String getCatalog() { return catalog; }
    public boolean getStatus(){ return status; }

}
