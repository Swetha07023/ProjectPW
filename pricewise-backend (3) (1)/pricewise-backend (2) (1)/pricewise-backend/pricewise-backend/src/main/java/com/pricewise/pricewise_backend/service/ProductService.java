//package com.pricewise.pricewise_backend.service;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.pricewise.pricewise_backend.dto.ProductDTO;
//
//@Service
//public class ProductService {
//
//    @Autowired
//    private AmazonSearchService amazonSearchService;
//
//    @Autowired
//    private FlipkartSearchService flipkartSearchService;
//
//    @Autowired
//    private WalmartSearchService walmartSearchService;
//
//    public ProductDTO searchProduct(String productName) {
//
//        ProductDTO dto = new ProductDTO();
//        dto.setProductName(productName);
//        dto.setImage("https://dummyimage.com/iphone.jpg");
//
//        dto.setAmazonPrice(amazonSearchService.fetchPrice(productName));
//        dto.setFlipkartPrice(flipkartSearchService.fetchPrice(productName));
//        dto.setWalmartPrice(walmartSearchService.fetchPrice(productName));
//
//        return dto;
//    }
//}
