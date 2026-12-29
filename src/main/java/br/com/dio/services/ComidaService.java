package br.com.dio.services;
import br.com.dio.domain.Comida;
import br.com.dio.repostirory.ComidaRepository;
import lombok.extern.log4j.Log4j2;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Log4j2
public class ComidaService {

    private ComidaRepository comidaRepository;

    public ComidaService(ComidaRepository comidaRepository) {
        this.comidaRepository = comidaRepository;
    }

    public void save(Comida comida){
        Objects.requireNonNull(comida, "Object Null");
        if (!isValidData(comida)){
            return;
        }
        comidaRepository.save(comida);
    }

    public Comida findById(Integer id){
        if(!isValidId(id))return null;
        return comidaRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Comida Dont exist"));
    }

    public void update(Comida comida){
        Objects.requireNonNull(comida, "Object Null");
        if (!isValidData(comida) || !isValidId(comida.getId())) return;
        comidaRepository.update(comida);
    }

    public void delete(Integer id){
        if (!isValidId(id)){
            return;
        }
        comidaRepository.delete(id);
    }

    public List<Comida> findAll(){
        return comidaRepository.findAll();
    }

    public List<Comida> findByName(String name){
        if(!isValidName(name)){
            return new ArrayList<>();
        }
        return comidaRepository.findByName(name);
    }

    private boolean isValidName(String name){
        if(name == null || name.isBlank()){
            log.warn("Name Null or Blank");
            return false;
        }

        return true;
    }
    private boolean isValidId(Integer id){
        if(id == null || id <= 0){
            log.warn("Id Null or Negative");
            return false;
        }
        return true;
    }

    private boolean isValidPrice(BigDecimal preco){
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0){
            log.warn("Price is Null or Negative");
            return false;
        }

        return true;
    }
    private boolean isValidRestauranteId(Integer id){
        if(id == null || id <= 0){
            log.warn("Id Restaurante is Null or Blank");
            return false;
        }
        return true;
    }

    private boolean isValidData(Comida comida){
        if (!isValidName(comida.getNome())) return false;
        if(comida.getDescricao() == null || comida.getDescricao().isBlank()){
            log.warn("Description Null Or Blank");
            return false;
        }
        if(comida.getRestaurante() == null || !isValidPrice(comida.getPreco()))return false;
        if (!isValidRestauranteId(comida.getRestaurante().getId())) return false;
        return true;
    }
}
