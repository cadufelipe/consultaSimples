package com.consultaSimples.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Data
@Entity
@Table(name = "item")
public class Item {
    @Id
    private Long id;

    private String name;
    private String value;

        public Item(Long id, String name, String value) {
        this.id = id;
        this.name = name;
        this.value = value;
    }

    public Item() {

    }
}
