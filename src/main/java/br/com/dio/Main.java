package br.com.dio;

import br.com.dio.domain.*;
import br.com.dio.domain.enums.Categoria;
import br.com.dio.domain.interfaces.Notificar;
import br.com.dio.repostirory.RestauranteRepository;
import br.com.dio.repostirory.UsuarioRepository;
import br.com.dio.services.PedidoServices;
import br.com.dio.services.RestauranteServices;
import br.com.dio.services.UserServices;
import lombok.extern.log4j.Log4j2;

import java.util.List;

@Log4j2
public class Main {
    public static void main(String[] args) {
        RestauranteRepository r = new RestauranteRepository();
        RestauranteServices res = new RestauranteServices(r);

        Restaurante restaurante = Restaurante.builder()
                .nome("Nanda Burger")
                .descricao("Hamburgers Gourmet")
                .categoria(Categoria.HAMBUERGUERIA)
                .build();
        List<Restaurante> restaurantes = res.findByName("Val");

        for (Restaurante f : restaurantes){
            log.info("'[{}]' - {} | Descrição: {}", f.getId(), f.getNome(), f.getDescricao());
        }

        res.delete(-8);
    }

}