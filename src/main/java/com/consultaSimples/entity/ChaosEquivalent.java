package com.consultaSimples.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "chaos_equivalent")
public class ChaosEquivalent {
    private Long chaosEquivalent;
}
