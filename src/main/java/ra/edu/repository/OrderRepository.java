package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.model.entity.Order;

public interface OrderRepository extends JpaRepository<Order, String> {
}