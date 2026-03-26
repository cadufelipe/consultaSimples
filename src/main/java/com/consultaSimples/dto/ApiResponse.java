package com.consultaSimples.dto;

import com.consultaSimples.entity.Lines;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ApiResponse {
    public Core core;

    public static class Core {

        @JsonProperty("lines")
        private List<Lines> Lines;

    }
}