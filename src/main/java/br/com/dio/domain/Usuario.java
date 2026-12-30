package br.com.dio.domain;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;


@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@ToString
@Builder
public class Usuario {

    @EqualsAndHashCode.Include
    private Integer id;

    private String nome;
    private String email;
    private String password;
    private String number;

}
