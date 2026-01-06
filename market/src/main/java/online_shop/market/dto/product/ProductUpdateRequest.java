package online_shop.market.dto.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductUpdateRequest {

    @NotNull(message = "mahsulotni tanlang")
    private Long id;

    @NotNull(message = "mahsulotni kiriting (category id)")
    private Long category_id;

    @NotBlank(message = "mahsulotni nomini kiriting")
    private String name;

    @NotBlank(message = "mahsulot xaqida tushuncha bering")
    private String description;

    @NotNull(message = "mahsulotni narxini kiriting")
    private Double price;

    @NotNull(message = "mahsulotdan qancha mavjud ekanligini kiriting")
    private Integer quantity;
}
