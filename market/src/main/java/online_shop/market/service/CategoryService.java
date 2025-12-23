package online_shop.market.service;

import online_shop.market.dto.category.CategoryCreateRequest;
import online_shop.market.dto.category.CategoryResponse;
import online_shop.market.dto.category.CategoryUpdateRequest;

import java.util.List;

public interface CategoryService {
    CategoryResponse newCategory(CategoryCreateRequest request);
    void updateCategory(CategoryUpdateRequest request);
    CategoryResponse getCategoryById(Long id);
    List<CategoryResponse> geyAllCategories();
    void deleteCategory(Long id);
}
