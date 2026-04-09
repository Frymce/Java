package model;

public class Products {
    private String name;
    private double price;
    private int stock;


    public Products(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
        
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
        
    }

    public int getStock() {
        return stock;
    }

    public  void setStock(int stock) {
        this.stock = stock;
        
    }

    public static int calculateTotalPrice(Products product, int quantity) {
        return (int) (product.getPrice() * quantity);
    }


}
