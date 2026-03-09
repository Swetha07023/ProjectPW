package com.pricewise.pricewise_backend.dto;

public class RawProduct {

    private String title;
    private double price;
    private String site;
    private String link;
    private String image;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getSite() { return site; }
    public void setSite(String site) { this.site = site; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}
