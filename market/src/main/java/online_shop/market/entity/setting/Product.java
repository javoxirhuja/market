package online_shop.market.entity.setting;

import jakarta.persistence.*;
import lombok.*;
import online_shop.market.enumaration.Category;

@Data
@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true)
    private Long id;

    private String imageURl;

    @Column(name = "category" , nullable = false)
    @Enumerated(EnumType.STRING)
    private Category category;

    @Column(name = "name" , nullable = false)
    private String name;

    @Column(name = "description" , nullable = false, length = 100)
    private String description;

    @Column(name = "price" , nullable = false)
    private Double price;

    @Column(name = "quantity" , nullable = false)
    private Integer quantity;
}
