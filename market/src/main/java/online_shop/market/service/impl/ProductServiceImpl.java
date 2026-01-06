package online_shop.market.service.impl;

import lombok.RequiredArgsConstructor;
import online_shop.market.dto.product.ProductCreateRequest;
import online_shop.market.dto.product.ProductResponse;
import online_shop.market.dto.product.ProductUpdateRequest;
import online_shop.market.entity.setting.Product;
import online_shop.market.handler.CustomNotFoundException;
import online_shop.market.repository.CustomerRepository;
import online_shop.market.repository.ProductRepository;
import online_shop.market.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;


    private ProductResponse mapToResponse(Product product){
        return ProductResponse.builder()
                .id(product.getId())
                .categoryName(product.getName())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .build();
    }

    @Override
    public void createProduct(ProductCreateRequest request) {
        Product product = new Product();
        product.setCategory(product.getCategory());
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        productRepository.save(product);
    }

    @Override
    public void updateProduct(ProductUpdateRequest request) {
        Product product = this.getProduct(request.getId());
        product.setId(request.getId());
        product.setCategory(product.getCategory());
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        productRepository.save(product);
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        List<Product> productList = productRepository.findAll();
        List<ProductResponse> responses = new ArrayList<>();
        for (Product product : productList){
            responses.add(mapToResponse(product));
        }
        return responses;
    }

    @Override
    public ProductResponse getProductById(Long id) {
        Product product = this.getProduct(id);
        return this.mapToResponse(product);
    }

    @Override
    public void deleteProductById(Long id) {
        Product product = this.getProduct(id);
        productRepository.delete(product);
    }

    private Product getProduct(Long id){
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isEmpty()){
            throw new CustomNotFoundException("Product not founded with this id");
        }
        return optionalProduct.get();
    }
}
