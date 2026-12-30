package br.com.dio.services;

import br.com.dio.domain.*;
import br.com.dio.repostirory.PedidoRepository;
import lombok.extern.log4j.Log4j2;
import java.util.List;
import java.util.Objects;
@Log4j2
public class PedidoServices {

    private PedidoRepository pedidoRepository = new PedidoRepository();

    public PedidoServices(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public void save(Pedido pedido){
        Objects.requireNonNull(pedido, "Object Null");
        if(!isValidUserId(pedido.getUsuario()))return;
        if(!isValidRestaurantId(pedido.getRestaurante())) return;
        if (pedido.getItemPedido() == null || pedido.getItemPedido().isEmpty()) {
            log.warn("Pedido sem itens");
            return;
        }
        pedidoRepository.save(pedido);
    }

    public boolean updateStatus(Pedido pedido){
        Objects.requireNonNull(pedido, "Pedido Null");
        if(!isValidId(pedido.getId())) return false;
        if(!isValidRestaurantId(pedido.getRestaurante()))return false;
        if(pedido.getStatus() == null) return false;
        return pedidoRepository.updateStatus(pedido);

    }

    public void delete(Integer id){
        if (!isValidId(id)){
            return;
        }
        pedidoRepository.delete(id);
    }

    public List<Pedido> findAll(){
        return pedidoRepository.findAll();
    }

    private boolean isValidName(String name){
        if(name == null || name.isBlank()){
            log.warn("Name Null or Blank");
            return false;
        }

        return true;
    }
    private boolean isValidId(Integer id){
        if(id == null || id < 0){
            log.warn("Id Null or Negative");
            return false;
        }
        return true;
    }

    private boolean isValidUserId(Usuario usuario){
        Objects.requireNonNull(usuario, "User null");
        if(usuario.getId() == null || usuario.getId() <= 0){
            log.warn("User Id Is null or Negative");
            return false;
        }
        return true;
    }

    private boolean isValidRestaurantId(Restaurante restaurante){
        Objects.requireNonNull(restaurante, "Restaurante null");
        if(restaurante.getId() == null || restaurante.getId() <=0){
            log.warn("Restaurante Id Is null or Negative");
            return false;
        }
        return true;
    }
}
