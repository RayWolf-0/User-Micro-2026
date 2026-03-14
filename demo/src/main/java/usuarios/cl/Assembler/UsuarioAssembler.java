package usuarios.cl.Assembler;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import usuarios.cl.Entity.Usuarios;
import usuarios.cl.DTO.UsuarioDTO;
@Component
public class UsuarioAssembler {
    public UsuarioDTO toDTO(Usuarios entity){
        if (entity == null) return null;

        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(entity.getIdUsuario());
        dto.setNombre(entity.getNombre());
        dto.setApellido(entity.getApellido());
        dto.setEmail(entity.getEmail());
        dto.setTipo_usuario(entity.getTipo_usuario());
        dto.setPuntos(entity.getPuntos());
        
        return dto;

    }

    public List<UsuarioDTO> toDTOList(List<Usuarios> entities){
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

}
