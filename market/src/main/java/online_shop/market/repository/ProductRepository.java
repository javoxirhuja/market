package online_shop.market.repository;

import online_shop.market.entity.setting.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
