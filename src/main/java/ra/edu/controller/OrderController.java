package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.OrderRequestDto;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Order;
import ra.edu.service.OrderService;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    // POST dùng để tạo tài nguyên mới
    // PUT thường dùng để cập nhật dữ liệu đã tồn tại
    // POST không idempotent vì gọi nhiều lần sẽ tạo nhiều order mới
    // PUT idempotent vì gọi nhiều lần vẫn cho cùng kết quả
    // Vì hệ thống tự sinh orderId nên trường hợp này phải dùng POST
    private final OrderService orderService;

    @PostMapping
    public ApiDataResponse<Order> createOrder(@RequestBody OrderRequestDto requestDto) {
        Order order = orderService.createOrder(requestDto);

        return new ApiDataResponse<>(
                true,
                "Tạo đơn hàng thành công",
                order,
                HttpStatus.CREATED
        );
    }
}