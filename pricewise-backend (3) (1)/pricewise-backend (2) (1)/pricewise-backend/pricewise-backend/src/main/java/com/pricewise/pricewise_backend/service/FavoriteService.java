package com.pricewise.pricewise_backend.service;

import com.pricewise.pricewise_backend.entity.Favorite;
import com.pricewise.pricewise_backend.entity.User;
import com.pricewise.pricewise_backend.repository.FavoriteRepository;
import com.pricewise.pricewise_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private UserRepository userRepository;

    public Favorite addFavorite(Long userId, Favorite favorite) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        favorite.setUser(user);
        return favoriteRepository.save(favorite);
    }

    public List<Favorite> getUserFavorites(Long userId) {
        return favoriteRepository.findByUserId(userId);
    }

    public void removeFavorite(Long favoriteId) {
        favoriteRepository.deleteById(favoriteId);
    }
}