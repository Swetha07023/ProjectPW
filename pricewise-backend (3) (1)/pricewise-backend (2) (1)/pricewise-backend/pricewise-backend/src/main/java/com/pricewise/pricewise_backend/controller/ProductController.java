package com.pricewise.pricewise_backend.controller;

import com.pricewise.pricewise_backend.service.SerpApiService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final SerpApiService serpApiService;

    public ProductController(SerpApiService serpApiService) {
        this.serpApiService = serpApiService;
    }

    @GetMapping("/search")
    public Map<String, Object> searchProduct(@RequestParam String query) {
        return serpApiService.searchProduct(query);
    }
}
