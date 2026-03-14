package usuarios.cl.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


//http://localhost:8080/api/usuarios/listar

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuarios {
    @JsonProperty("idUsuario")
    private String idUsuario;

    @JsonProperty("Nombre") 
    private String Nombre;

    @JsonProperty("Apellido") 
    private String Apellido;

    @JsonProperty("Email")
    private String Email;

    @JsonProperty("contrasena")
    private String contrasena;

    @JsonProperty("fecha_nacimiento")
    private String fecha_nacimiento;

    @JsonProperty("Tipo_usuario")
    private String Tipo_usuario;

    @JsonProperty("telefono")
    private String telefono;

    @JsonProperty("direccion")
    private String direccion;

    @JsonProperty("puntos")
    private Integer puntos;

    @JsonProperty("imagen")
    private String imagen;
}
