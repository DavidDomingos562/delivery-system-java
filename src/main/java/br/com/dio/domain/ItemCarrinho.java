package br.com.dio.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public class ItemCarrinho {
    private Comida comida;
    private int quantidade;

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
