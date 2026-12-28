
package com.ayman.aifashionstylist.service;

import com.ayman.aifashionstylist.entity.Category;
import com.ayman.aifashionstylist.entity.ClothingItem;
import com.ayman.aifashionstylist.entity.User;
import com.ayman.aifashionstylist.repository.CategoryRepository;
import com.ayman.aifashionstylist.repository.ClothingItemRepository;
import com.ayman.aifashionstylist.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.ayman.aifashionstylist.dto.ClothingItemApiResponse;
import java.util.List;

@Service
@Transactional
public class ClothingItemService {

    private final ClothingItemRepository clothingItemRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ClothingItemService(
            ClothingItemRepository clothingItemRepository,
            UserRepository userRepository,
            CategoryRepository categoryRepository) {
        this.clothingItemRepository = clothingItemRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    public ClothingItemApiResponse createClothingItem(
            String name, String color, String season,
            String occasion, String imageUrl,
            Long userId, Long categoryId) {

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Clothing item name is required."
            );
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found."
                ));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found."
                ));

        ClothingItem item = new ClothingItem();
        item.setName(name.trim());
        item.setColor(color);
        item.setSeason(season);
        item.setOccasion(occasion);
        item.setImageUrl(imageUrl);
        item.setUser(user);
        item.setCategory(category);

        return toResponse(clothingItemRepository.save(item));
    }

    @Transactional(readOnly = true)
    public List<ClothingItemApiResponse> getUserClothingItems(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found."
            );
        }

        return clothingItemRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void deleteClothingItem(Long itemId, Long userId) {
        ClothingItem item = clothingItemRepository
                .findByIdAndUserId(itemId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Clothing item not found."
                ));

        clothingItemRepository.delete(item);
    }

    private ClothingItemApiResponse toResponse(ClothingItem item) {
        return new ClothingItemApiResponse(
                item.getId(),
                item.getName(),
                item.getColor(),
                item.getSeason(),
                item.getOccasion(),
                item.getImageUrl(),
                item.getCategory().getId(),
                item.getCategory().getName(),
                item.getUser().getId()
        );
    }
}
