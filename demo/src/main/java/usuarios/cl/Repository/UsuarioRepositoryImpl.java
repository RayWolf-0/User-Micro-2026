package usuarios.cl.Repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;

import usuarios.cl.Entity.Usuarios;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String PATH = "demo/src/main/resources/usuarios.json";

    @Override
    public List<Usuarios> findAll() {
        try {
            ClassPathResource resource = new ClassPathResource("usuarios.json");

            if (!resource.exists()) {
                System.out.println("ERROR: No se encontró usuarios.json en resources");
                return new ArrayList<>();
            }

            File file = resource.getFile();
            return new ArrayList<>(Arrays.asList(objectMapper.readValue(file, Usuarios[].class)));
        } catch (IOException e) {
            System.out.println("Error al leer JSON: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public Usuarios save(Usuarios usuario) {
        List<Usuarios> usuarios = findAll();
        usuarios.removeIf(u -> u.getIdUsuario().equals(usuario.getIdUsuario()));
        usuarios.add(usuario);
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(PATH), usuarios);

        } catch (IOException e) {
            e.printStackTrace();
        }
        return usuario;

    }

    @Override
    public void deleteById(String id) {
        List<Usuarios> usuarios = findAll();
        if (usuarios.removeIf(u -> u.getIdUsuario().equals(id))) {
            try {
                objectMapper.writeValue(new File(PATH), usuarios);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public Optional<Usuarios> findById(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

}
