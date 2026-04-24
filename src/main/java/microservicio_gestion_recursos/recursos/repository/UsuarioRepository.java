package microservicio_gestion_recursos.recursos.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import microservicio_gestion_recursos.recursos.model.Usuario;

@Repository
public class UsuarioRepository {

    private List <Usuario> usuarios = new ArrayList<>();

    public List<Usuario> listarUsuarios(){
        return this.usuarios;
    }

    public Usuario buscarPorCorreo(String correo){
        for (Usuario usuario : usuarios) {
            if(usuario.getCorreo() == correo){
                return usuario;
            }
        }
        return null;
    }

    public Usuario guardarUsuario(Usuario usuario){
        this.usuarios.add(usuario);
        return usuario;
    }

    public Usuario editarUsuario(Usuario usuario){
        for (Usuario u : usuarios) {
            if(u.getCorreo() == usuario.getCorreo()){
                u.setNombre(usuario.getNombre());
                u.setApellido(usuario.getApellido());
                u.setRol_id(usuario.getRol_id());
                u.setUid_firebase(usuario.getUid_firebase());
                return u;
            }
        }
        return null;
    }

    public boolean eliminarUsuario(String correo){
        return usuarios.removeIf(usuario -> correo.equals(usuario.getCorreo()));
    }
    
    
}
