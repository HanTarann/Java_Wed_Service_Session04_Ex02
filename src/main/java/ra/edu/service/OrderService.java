
package ra.edu.service;

import ra.edu.model.dto.request.OrderRequestDto;
import ra.edu.model.entity.Order;

public interface OrderService {
    Order createOrder(OrderRequestDto requestDto);
}