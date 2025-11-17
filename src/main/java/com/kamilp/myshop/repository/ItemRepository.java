package com.kamilp.myshop.repository;

import com.kamilp.myshop.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // interfejs jest komponentem typu repozytorium
public interface ItemRepository extends JpaRepository<Item, Long> {
    // Interfejs repozytorium dla encji Item, dziedziczący po JpaRepository, zapewniający gotowe metody do operacji na bazie danych
}
