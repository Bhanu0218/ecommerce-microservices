package com.shoppy.items.repo;

import com.shoppy.items.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    Item findByName(String name);
    Item findByCategory(String category);
    Item findByBrand(String brand);
}
