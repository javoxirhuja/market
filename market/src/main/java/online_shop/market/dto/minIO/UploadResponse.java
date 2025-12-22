package online_shop.market.dto.minIO;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UploadResponse {
    private String fileName;
    private String url;
}
