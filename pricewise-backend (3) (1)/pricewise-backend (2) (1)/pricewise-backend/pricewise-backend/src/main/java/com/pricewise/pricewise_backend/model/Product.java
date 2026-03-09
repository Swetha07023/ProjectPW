package com.pricewise.pricewise_backend.model;

public class Product {

    private String title;
    private double price;
    private String image;
    private String link;
    private String seller;

    public Product(String title, double price, String image, String link, String seller) {
        this.title = title;
        this.price = price;
        this.image = image;
        this.link = link;
        this.seller = seller;
    }

    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public String getImage() { return image; }
    public String getLink() { return link; }
    public String getSeller() { return seller; }
}