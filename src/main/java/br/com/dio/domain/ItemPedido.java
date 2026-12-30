package br.com.dio.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Builder
public class ItemPedido {
    private Comida comida;
    private int quantidade;
    private BigDecimal precoUnitario;

    public BigDecimal calcularCarrinho() {
        return comida.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }

    //Metodo Criado Para Remover Somente uma unidade
    public void diminuirUmaUnidade(){
        if(quantidade > 0){
            quantidade--;
        }
    }
}
