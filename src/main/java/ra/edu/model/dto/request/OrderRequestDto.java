
package ra.edu.model.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequestDto {
    private String customerName;

    private String address;

    private String productId;

    private int quantity;
}