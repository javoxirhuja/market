package online_shop.market.service.impl;


import lombok.RequiredArgsConstructor;
import online_shop.market.dto.category.CategoryCreateRequest;
import online_shop.market.dto.category.CategoryResponse;
import online_shop.market.dto.category.CategoryUpdateRequest;
import online_shop.market.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    @Override
    public CategoryResponse newCategory(CategoryCreateRequest request) {
        return null;
    }

    @Override
    public void updateCategory(CategoryUpdateRequest request) {

    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        return null;
    }

    @Override
    public List<CategoryResponse> geyAllCategories() {
        return List.of();
    }

    @Override
    public void deleteCategory(Long id) {

    }
}
