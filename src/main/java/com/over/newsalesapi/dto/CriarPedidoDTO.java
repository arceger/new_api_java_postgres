package com.over.newsalesapi.dto;


import lombok.Getter;
import lombok.Setter;

public class CriarPedidoDTO {

    @Getter
    @Setter
    private Long itemId;
    @Getter
    @Setter
    private Integer quantidade;
}
