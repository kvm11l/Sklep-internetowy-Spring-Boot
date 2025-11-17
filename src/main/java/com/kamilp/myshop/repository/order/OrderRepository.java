package com.kamilp.myshop.repository.order;

import com.kamilp.myshop.model.Order.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Adnotacja Springa oznaczająca, że interfejs jest komponentem typu repozytorium
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Interfejs repozytorium dla encji Order, dziedziczący po JpaRepository, zapewniający gotowe metody do operacji na bazie danych
}
