package online_shop.market.service.impl;

import lombok.RequiredArgsConstructor;
import online_shop.market.dto.product.ProductCreateRequest;
import online_shop.market.dto.product.ProductResponse;
import online_shop.market.dto.product.ProductUpdateRequest;
import online_shop.market.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    @Override
    public ProductResponse createProduct(ProductCreateRequest request) {
        return null;
    }

    @Override
    public void updateProduct(ProductUpdateRequest request) {

    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return List.of();
    }

    @Override
    public ProductResponse getProductById(Long id) {
        return null;
    }

    @Override
    public void deleteProductById(Long id) {

    }
}
