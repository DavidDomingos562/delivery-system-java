package br.com.dio.domain;

import br.com.dio.domain.enums.StatusPedido;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Getter
@Setter
@Builder
public class Pedido {
    private int id;
    private final Usuario usuario;
    private final Restaurante restaurante;
    private LocalDateTime dateTime = LocalDateTime.now();
    private final List<ItemPedido> itemPedido;
    private BigDecimal preco;
    private StatusPedido status =  StatusPedido.PENDENTE;



}
