package com.consultaSimples.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class Lines {

    @Id
    private Long id;
    private DetailsId detailsId;
    private ChaosEquivalent chaosEquivalent;
    private Pay pay;
    private Receive receive;

    public List<Lines> lines = new ArrayList<>();

}
