package com.pricewise.pricewise_backend.dto;

public class ComparedProductDTO {

    private String productName;
    private String image;

    private String amazonPrice = "Not available";
    private String flipkartPrice = "Not available";
    private String walmartPrice = "Not available";

    // getters & setters
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getAmazonPrice() { return amazonPrice; }
    public void setAmazonPrice(String amazonPrice) { this.amazonPrice = amazonPrice; }

    public String getFlipkartPrice() { return flipkartPrice; }
    public void setFlipkartPrice(String flipkartPrice) { this.flipkartPrice = flipkartPrice; }

    public String getWalmartPrice() { return walmartPrice; }
    public void setWalmartPrice(String walmartPrice) { this.walmartPrice = walmartPrice; }
}
