package br.com.dio.domain;

import br.com.dio.domain.enums.Categoria;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Builder
@ToString
public class Restaurante {

    @EqualsAndHashCode.Include
    private Integer id;

    private String nome;
    private String descricao;
    private Categoria categoria;
}
