
package com.ayman.aifashionstylist.service;

import com.ayman.aifashionstylist.entity.Category;
import com.ayman.aifashionstylist.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(String name, String description) {

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Category name is required."
            );
        }

        String normalizedName = name.trim();

        if (categoryRepository.existsByName(normalizedName)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A category with this name already exists."
            );
        }

        Category category = new Category();
        category.setName(normalizedName);
        category.setDescription(description);

        return categoryRepository.save(category);
    }

    @Transactional(readOnly = true)
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Category getCategoryById(Long id) {

        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found."
                ));
    }

    public Category updateCategory(
            Long id,
            String name,
            String description) {

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Category name is required."
            );
        }

        Category category = getCategoryById(id);
        String normalizedName = name.trim();

        if (!category.getName().equalsIgnoreCase(normalizedName)
                && categoryRepository.existsByName(normalizedName)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A category with this name already exists."
            );
        }

        category.setName(normalizedName);
        category.setDescription(description);

        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {

        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}
