package com.consultaSimples.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ApiResponse {
    private Core core;

    public static class Core {
        private List<ItemDTO> items;

    }
}