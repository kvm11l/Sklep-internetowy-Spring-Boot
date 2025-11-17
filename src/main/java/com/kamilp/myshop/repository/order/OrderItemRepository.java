package com.kamilp.myshop.repository.order;

import com.kamilp.myshop.model.Order.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository // Adnotacja Springa oznaczająca, że interfejs jest komponentem typu repozytorium
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrderId(Long orderId);
    void deleteByOrderId(Long orderId);
    // Interfejs repozytorium dla encji OrderItem, dziedziczący po JpaRepository, zapewniający gotowe metody do operacji na bazie danych
}
