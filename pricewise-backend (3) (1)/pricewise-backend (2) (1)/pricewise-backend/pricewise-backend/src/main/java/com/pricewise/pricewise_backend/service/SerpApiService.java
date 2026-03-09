package com.pricewise.pricewise_backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class SerpApiService {

    private final String API_KEY = "68f17b521654300636710874fc153b72e115b92dfe7e94cef893ca9473d5c501";  // 🔥 Put your real key here

    public Map<String, Object> searchProduct(String query) {

        String url = "https://serpapi.com/search.json"
                + "?engine=google_shopping"
                + "&q=" + query
                + "&num=10" 
                + "&api_key=" + API_KEY;

        RestTemplate restTemplate = new RestTemplate();
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);

        List<Map<String, Object>> shoppingResults =
                (List<Map<String, Object>>) response.get("shopping_results");

        List<Map<String, Object>> allStores = new ArrayList<>();
        Map<String, Object> lowestOffer = null;

        double lowestPrice = Double.MAX_VALUE;

        if (shoppingResults != null) {

            for (Map<String, Object> item : shoppingResults) {

                Map<String, Object> storeData = new HashMap<>();

                String store = item.get("source") != null
                        ? item.get("source").toString()
                        : "Unknown";

                // ✅ Get EXACT formatted price string
                String formattedPrice = null;
                if (item.get("price") != null) {
                    formattedPrice = item.get("price").toString();
                }

                // ✅ Extract numeric price for comparison only
                Double extractedPrice = null;
                if (item.get("extracted_price") != null) {
                    extractedPrice = Double.valueOf(item.get("extracted_price").toString());
                }

                String image = item.get("thumbnail") != null
                        ? item.get("thumbnail").toString()
                        : null;

                String link = item.get("link") != null
                        ? item.get("link").toString()
                        : null;

                storeData.put("store", store);
                storeData.put("price", formattedPrice);  // 🔥 exact string from SerpApi
                storeData.put("image", image);
                storeData.put("url", link);

                allStores.add(storeData);

                // ✅ Find lowest price
                if (extractedPrice != null && extractedPrice < lowestPrice) {
                    lowestPrice = extractedPrice;
                    lowestOffer = storeData;
                }
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("productName", query);
        result.put("lowestOffer", lowestOffer);
        result.put("allStores", allStores);

        return result;
    }
}
