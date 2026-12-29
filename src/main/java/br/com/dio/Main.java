package br.com.dio;

import br.com.dio.domain.*;
import br.com.dio.domain.enums.Categoria;
import br.com.dio.domain.interfaces.Notificar;
import br.com.dio.repostirory.ComidaRepository;
import br.com.dio.repostirory.RestauranteRepository;
import br.com.dio.repostirory.UsuarioRepository;
import br.com.dio.services.ComidaService;
import br.com.dio.services.PedidoServices;
import br.com.dio.services.RestauranteServices;
import br.com.dio.services.UserServices;
import lombok.extern.log4j.Log4j2;

import java.awt.datatransfer.ClipboardOwner;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Log4j2
public class Main {
    public static void main(String[] args) {
        RestauranteRepository r = new RestauranteRepository();
        RestauranteServices res = new RestauranteServices(r);
        UsuarioRepository urs = new UsuarioRepository();
        UserServices userServices = new UserServices(urs);
        ComidaRepository comidaRepository = new ComidaRepository();
        ComidaService comidaService = new ComidaService(comidaRepository);


        Restaurante restaurante = Restaurante.builder()
                .id(2)
                .build();
        List<Restaurante> restaurantes = res.findByName("Val");

//        for (Restaurante f : restaurantes){
//            log.info("'[{}]' - {} | Descrição: {}", f.getId(), f.getNome(), f.getDescricao());
//        }

//        Usuario usuario = Usuario.builder()
//                .nome("Lucas")
//                .email("lukinhasdograu12@gmail.com")
//                .id(5)
//                .password("lucas123")
//                .number("(88)98854-1535")
//                .build();
//        List<Usuario> users = userServices.findAll();
//        for (Usuario f : users){
//            log.info("'[{}]' - {} | Email: {}", f.getId(), f.getNome(), f.getEmail());
//        }

        Comida comida = Comida.builder()
                .nome("Pizza FranBacon")
                .preco(BigDecimal.valueOf(45))
                .descricao("Massa Artesanal, Frango e Bacon, Cebola Caramelizada, Creme Chease")
                .restaurante(restaurante)
                .build();

//        List<Comida> comidas = comidaService.findAll();
//        for (Comida c : comidas){
//            log.info("{} - {} - {}", c.getRestaurante().getNome(),c.getNome(), c.getPreco());
//        }
    }

}