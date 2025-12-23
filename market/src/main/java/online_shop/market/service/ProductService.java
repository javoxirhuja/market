package online_shop.market.service;

import online_shop.market.dto.product.ProductCreateRequest;
import online_shop.market.dto.product.ProductResponse;
import online_shop.market.dto.product.ProductUpdateRequest;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(ProductCreateRequest request);
    void updateProduct(ProductUpdateRequest request);
    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(Long id);
    void deleteProductById(Long id);
}
