package com.consultaSimples.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "details_id")
public class DetailsId {
    private String detailsId;
}
