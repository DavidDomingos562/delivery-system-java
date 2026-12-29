package br.com.dio.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class Comida {
    private int id;
    private Restaurante restaurante;
    private String nome;
    private String descricao;
    private BigDecimal preco;




    @Override
    public String toString() {
        return "Comida{" +
                "restaurante=" + restaurante.getNome() +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", preco=" + preco +
                '}';
    }
}
