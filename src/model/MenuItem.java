package model;

public class MenuItem {

    private int id;
    private String itemName;
    private String category;
    private double price;
    private String status;

    // Empty Constructor
    public MenuItem() {
    }

    // Constructor without ID (for INSERT)
    public MenuItem(String itemName, String category, double price, String status) {
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.status = status;
    }

    // Constructor with ID (for UPDATE)
    public MenuItem(int id, String itemName, String category, double price, String status) {
        this.id = id;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.status = status;
    }

    // Getters & Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}