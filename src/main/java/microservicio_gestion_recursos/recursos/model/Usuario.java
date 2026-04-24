package microservicio_gestion_recursos.recursos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Usuario {

    private String uid_firebase;
    private String nombre;
    private String apellido;
    private String correo;
    private String rol_id;
}
