package usuarios.cl.DTO;

import lombok.Data;

@Data
public class UsuarioDTO {

        private String idUsuario;
        private String nombre;
        private String apellido;
        private String email;
        private String tipo_usuario;
        private Integer puntos;
    
        

}
