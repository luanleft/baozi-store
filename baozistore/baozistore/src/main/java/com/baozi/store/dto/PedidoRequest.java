package com.baozi.store.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// Corpo do POST /pedidos: segue os atributos sugeridos no enunciado
public record PedidoRequest(
        @NotNull Long clienteId,
        @NotNull Long produtoId,
        @NotNull @Positive Integer quantidade) {
}
