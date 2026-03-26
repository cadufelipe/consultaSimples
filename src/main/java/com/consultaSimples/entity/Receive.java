package com.consultaSimples.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "receive")
public class Receive {
    @Id
    private Long id;
    private Long league_id;
    private Long pay_currency_id;
    private Long get_currency_id;
    private String sample_time_utc;
    private Long count;
    private Float value;
    private Long data_point_count;
    private Boolean includes_secondary;
    private Long listing_count;

}