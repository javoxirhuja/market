package online_shop.market.dto;

import lombok.*;
import online_shop.market.enumaration.Category;

@Data

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductCreateRequest {

    private String imageURl;

    private Category category;

    private String name;

    private String description;

    private Double price;

    private Integer quantity;

}
