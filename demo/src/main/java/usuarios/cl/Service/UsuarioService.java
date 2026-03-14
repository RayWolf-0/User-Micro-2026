package usuarios.cl.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import usuarios.cl.Entity.Usuarios;
import usuarios.cl.DTO.UsuarioDTO; 
import usuarios.cl.Repository.UsuarioRepository; 
import usuarios.cl.Assembler.UsuarioAssembler;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository; 

    @Autowired
    private UsuarioAssembler usuarioAssembler; 

    public List<UsuarioDTO> obtenerTodos() {
        List<Usuarios> entidades = usuarioRepository.findAll();
        return usuarioAssembler.toDTOList(entidades);
    }
}
