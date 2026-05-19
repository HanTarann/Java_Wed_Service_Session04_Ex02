package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.model.dto.request.OrderRequestDto;
import ra.edu.model.entity.Order;
import ra.edu.repository.OrderRepository;
import ra.edu.service.OrderService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    @Override
    public Order createOrder(OrderRequestDto requestDto) {

        Order order = Order.builder()
                .orderId(UUID.randomUUID().toString())
                .customerName(requestDto.getCustomerName())
                .address(requestDto.getAddress())
                .productId(requestDto.getProductId())
                .quantity(requestDto.getQuantity())
                .build();

        return orderRepository.save(order);
    }
}