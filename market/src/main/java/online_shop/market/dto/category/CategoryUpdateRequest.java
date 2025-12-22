package online_shop.market.dto.category;

import lombok.Data;

@Data
public class CategoryUpdateRequest {

    private String name;
    private String slug;
    private Long parentId;
}
