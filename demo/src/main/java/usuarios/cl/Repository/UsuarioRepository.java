package usuarios.cl.Repository;

import java.util.List;
import java.util.Optional;

import usuarios.cl.Entity.Usuarios;

public interface UsuarioRepository {
    List<Usuarios> findAll();
    Optional<Usuarios> findById(String id);
    Usuarios save(Usuarios usuario);
    void deleteById(String id);

}
