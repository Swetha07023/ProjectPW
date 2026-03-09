package com.pricewise.pricewise_backend.controller;

import com.pricewise.pricewise_backend.entity.Favorite;
import com.pricewise.pricewise_backend.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @PostMapping("/{userId}")
    public Favorite addFavorite(@PathVariable Long userId,
                                @RequestBody Favorite favorite) {
        return favoriteService.addFavorite(userId, favorite);
    }

    @GetMapping("/{userId}")
    public List<Favorite> getFavorites(@PathVariable Long userId) {
        return favoriteService.getUserFavorites(userId);
    }

    @DeleteMapping("/{favoriteId}")
    public void deleteFavorite(@PathVariable Long favoriteId) {
        favoriteService.removeFavorite(favoriteId);
    }
}