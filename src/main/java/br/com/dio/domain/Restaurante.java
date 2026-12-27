package br.com.dio.domain;

import br.com.dio.domain.enums.Categoria;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Builder
public class Restaurante {

    @EqualsAndHashCode.Include
    private int id;

    private String nome;
    private String descricao;
    private Categoria categoria;


    @Override
    public String toString() {
        return "Restaurante{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", categoria=" + categoria +
                '}';
    }


}
