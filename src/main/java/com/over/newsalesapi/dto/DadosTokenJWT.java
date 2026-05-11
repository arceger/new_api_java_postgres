package com.over.newsalesapi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DadosTokenJWT {
    private String token;
    private String name;
    private String role;
}
