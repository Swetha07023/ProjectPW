package com.pricewise.pricewise_backend.dto;

import java.util.List;

public class ProductDTO {

    private String productName;
    private String image;
    private double lowestPrice;
    private List<OfferDTO> offers;

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public double getLowestPrice() { return lowestPrice; }
    public void setLowestPrice(double lowestPrice) { this.lowestPrice = lowestPrice; }

    public List<OfferDTO> getOffers() { return offers; }
    public void setOffers(List<OfferDTO> offers) { this.offers = offers; }
}
