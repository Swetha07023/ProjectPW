package com.pricewise.pricewise_backend.dto;

public class OfferDTO {

    private String site;
    private double price;
    private String link;

    public String getSite() { return site; }
    public void setSite(String site) { this.site = site; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
}
