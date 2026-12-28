package br.com.dio.services;


import br.com.dio.domain.Usuario;
import br.com.dio.repostirory.UsuarioRepository;
import lombok.extern.log4j.Log4j2;
import org.mindrot.jbcrypt.BCrypt;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Log4j2
public class UserServices {
    private UsuarioRepository usuarioRepository;

    public UserServices(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void save(Usuario usuario){
        Objects.requireNonNull(usuario, "Object Null");
        if (!isValidData(usuario) || !isValidPassword(usuario.getPassword())){
            return;
        }
        usuarioRepository.save(usuario);
    }

    public void update(Usuario usuario){
        Objects.requireNonNull(usuario, "Object Null");
        if (!isValidData(usuario) || !isValidId(usuario.getId())) return;

        usuarioRepository.update(usuario);
    }

    public void updatePassword(Integer id, String newPassword){
        if (!isValidId(id)) return;
        if (!isValidPassword(newPassword)) return;
        usuarioRepository.updatePassword(id, newPassword);
    }

    public void delete(Integer id){
        if (!isValidId(id)){
            return;
        }
        usuarioRepository.delete(id);
    }

    public List<Usuario> findAll(){
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> findByEmail(String email){
        if(!isValidEmail(email)){
            return Optional.empty();
        }
        return usuarioRepository.findByEmail(email);
    }

    public Optional<Usuario> login(String email, String password){
        if (!isValidEmail(email) || !isValidPassword(password)) return Optional.empty();

        return usuarioRepository.findByEmail(email).filter(p -> BCrypt.checkpw(password, p.getPassword()));

    }

    private boolean isValidEmail(String email){
        if (email == null || email.isBlank()){
            log.warn("Email is Null Or Blank");
        }
        return true;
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
    private boolean isValidPassword(String password){
        if(password == null || password.isBlank()){
            log.warn("Password Null Or Blank");
            return false;
        }
        return true;
    }

    private boolean isValidNumber(String number){
        if(number == null || number.isBlank()){
            log.warn("Number Null Or Blank");
            return false;
        }
        return true;
    }



    private boolean isValidData(Usuario usuario){
        if (!isValidName(usuario.getNome())){
            return false;
        }
        if(!isValidEmail(usuario.getEmail())){
            return false;
        }
        if(!isValidNumber(usuario.getNumber())){
            return false;
        }

        return true;
    }

}
