package br.com.dio.services;

import br.com.dio.domain.Restaurante;
import br.com.dio.repostirory.RestauranteRepository;
import lombok.extern.log4j.Log4j2;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Log4j2
public class RestauranteServices {
    private RestauranteRepository restauranteRepository;

    public RestauranteServices(RestauranteRepository restauranteRepository) {
        this.restauranteRepository = restauranteRepository;
    }

    public void save(Restaurante restaurante){
        Objects.requireNonNull(restaurante, "Object Null");
        if (!isValidData(restaurante)){
            return;
        }
        restauranteRepository.save(restaurante);
    }

    public void update(Restaurante restaurante){
        if (!isValidData(restaurante) || !isValidId(restaurante.getId())) return;
        restauranteRepository.update(restaurante);
    }

    public void delete(Integer id){
        if (!isValidId(id)){
            return;
        }
        restauranteRepository.delete(id);
    }

    public List<Restaurante> findAll(){
        return restauranteRepository.findAll();
    }

    public List<Restaurante> findByName(String name){
        if(!isValidName(name)){
            return new ArrayList<>();
        }
        return restauranteRepository.findByName(name);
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

    private boolean isValidData(Restaurante restaurante){
        if (!isValidName(restaurante.getNome())){
            return false;
        }
        if(restaurante.getDescricao() == null || restaurante.getDescricao().isBlank()){
            log.warn("Description Null Or Blank");
            return false;
        }
        if(restaurante.getCategoria() == null){
            log.warn("Categoria Is Null Or Blank");
            return false;
        }
        return true;
    }



}
