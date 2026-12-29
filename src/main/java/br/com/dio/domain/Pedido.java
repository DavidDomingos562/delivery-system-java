package br.com.dio.domain;

import br.com.dio.domain.enums.StatusPedido;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class Pedido {
    private Integer id;
    private final Usuario usuario;
    private final Restaurante restaurante;
    @Builder.Default
    private LocalDateTime dateTime = LocalDateTime.now();
    private final List<ItemPedido> itemPedido;
    private BigDecimal preco;
    @Builder.Default
    private StatusPedido status =  StatusPedido.PENDENTE;

    public BigDecimal calcularPedido(){
        return itemPedido.stream().map(b -> b.getPrecoUnitario().multiply(BigDecimal.valueOf(b.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


}
