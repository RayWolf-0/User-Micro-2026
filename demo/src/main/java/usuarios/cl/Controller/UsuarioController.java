package usuarios.cl.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import usuarios.cl.DTO.UsuarioDTO;
import usuarios.cl.Service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios") // Esta será la URL base
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/listar")
    public List<UsuarioDTO> listarTodo() {
        return usuarioService.obtenerTodos();
    }
}