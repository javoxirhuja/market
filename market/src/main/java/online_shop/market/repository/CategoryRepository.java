package online_shop.market.repository;

import online_shop.market.entity.category.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findSlug(String slug);

    List<Category> findByParent_Id(Long parentId);
}
