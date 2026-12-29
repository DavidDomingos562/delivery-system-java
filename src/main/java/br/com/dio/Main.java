package br.com.dio;

import br.com.dio.domain.*;
import br.com.dio.domain.enums.Categoria;
import br.com.dio.domain.enums.StatusPedido;
import br.com.dio.domain.interfaces.Notificar;
import br.com.dio.repostirory.ComidaRepository;
import br.com.dio.repostirory.PedidoRepository;
import br.com.dio.repostirory.RestauranteRepository;
import br.com.dio.repostirory.UsuarioRepository;
import br.com.dio.services.ComidaService;
import br.com.dio.services.PedidoServices;
import br.com.dio.services.RestauranteServices;
import br.com.dio.services.UserServices;
import lombok.extern.log4j.Log4j2;

import java.awt.datatransfer.ClipboardOwner;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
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
        PedidoRepository pedidoRepository = new PedidoRepository();
        PedidoServices pedidoServices = new PedidoServices(pedidoRepository);


        Restaurante restaurante = Restaurante.builder()
                .id(8)
                .build();

        Usuario usuario = Usuario.builder()
                .id(1)
                .build();

        Comida comida = comidaService.findById(20);

        ItemPedido i01 = ItemPedido.builder()
                .comida(comida)
                .quantidade(1)
                .precoUnitario(comida.getPreco())
                .build();
        List<ItemPedido> itens = new ArrayList<>();
        itens.add(i01);
        Pedido p = Pedido.builder()
                .usuario(usuario)
                .itemPedido(itens)
                .restaurante(restaurante)
                .build();

        pedidoServices.save(p);
    }

}