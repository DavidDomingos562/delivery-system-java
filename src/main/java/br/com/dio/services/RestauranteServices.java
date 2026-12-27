package br.com.dio.services;

import br.com.dio.domain.Comida;
import br.com.dio.domain.Restaurante;
import br.com.dio.domain.enums.Categoria;
import br.com.dio.repostirory.RestauranteRepository;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class RestauranteServices {
    private RestauranteRepository restauranteRepository;

    public RestauranteServices(RestauranteRepository restauranteRepository) {
        this.restauranteRepository = restauranteRepository;
    }

    public void save(Restaurante restaurante){
        restauranteRepository.save(restaurante);
    }

    public void update(Restaurante restaurante){
        restauranteRepository.update(restaurante);
    }

    public void delete(int id){
        restauranteRepository.delete(id);
    }

    public List<Restaurante> findAll(){
        return restauranteRepository.findAll();
    }

    public List<Restaurante> findByName(String name){
        return restauranteRepository.findByName(name);
    }



}
