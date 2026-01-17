package com.laura.api.product.product_api.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.laura.api.product.product_api.models.Category;
import com.laura.api.product.product_api.models.dto.CategoryDTO;
import com.laura.api.product.product_api.repositories.CategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<CategoryDTO> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(category -> new CategoryDTO(category.getId(), category.getNome()))
                .collect(Collectors.toList());
    }

    public CategoryDTO save(CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setId(categoryDTO.getId());
        category.setNome(categoryDTO.getNome());
        Category saved = categoryRepository.save(category);
        return new CategoryDTO(saved.getId(), saved.getNome());
    }

    public CategoryDTO delete(String categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        categoryRepository.delete(category);
        return new CategoryDTO(category.getId(), category.getNome());
    }

    public CategoryDTO editCategory(String categoryId, CategoryDTO categoryDTO) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (categoryDTO.getNome() != null && !categoryDTO.getNome().equals(category.getNome())) {
            category.setNome(categoryDTO.getNome());
        }

        category = categoryRepository.save(category);
        return new CategoryDTO(category.getId(), category.getNome());
    }

    public Page<CategoryDTO> getAllPage(Pageable page) {
        return categoryRepository.findAll(page)
                .map(category -> new CategoryDTO(category.getId(), category.getNome()));
    }
}
