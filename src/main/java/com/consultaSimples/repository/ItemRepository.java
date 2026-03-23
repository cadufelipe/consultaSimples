package com.consultaSimples.repository;

import com.consultaSimples.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ItemRepository extends JpaRepository<Item, String> {

}
