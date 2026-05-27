package br.com.vale.pedidos.api.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ItemPedido {
    private UUID id =  UUID.randomUUID();
    private Produto produto;
    private Integer quantidade;
}
