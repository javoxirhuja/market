package online_shop.market.dto.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductCreateRequest {

    @NotNull(message = "Mahsulot turini tanlang")
    private Long category_id;

    @NotBlank(message = "Maxsulotni nomini kiriting")
    private String name;

    @NotBlank(message = "Mahsulot xaqida tushuncha bering")
    private String description;

    @NotNull(message = "Mahsulot narxini kiriting")
    private Double price;

    @NotNull(message = "mahsulotni nechta mavjud ekanligini kiritinig")
    private Integer quantity;

}