package microservicio_gestion_recursos.recursos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import microservicio_gestion_recursos.recursos.model.Usuario;
import microservicio_gestion_recursos.recursos.repository.UsuarioRepository;


@Service

public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> obtenerTodosLosUsuarios(){
        return usuarioRepository.listarUsuarios();
    }

    public Usuario getUsuarioByCorreo(String correo){
        if(correo != null){
            return usuarioRepository.buscarPorCorreo(correo);
        }
        return null;
    }

    public Usuario saveUsuario(Usuario usuario){
        if(usuarioRepository.buscarPorCorreo(usuario.getCorreo()) == null){
            return usuarioRepository.guardarUsuario(usuario);
        }
        return null;
    }

    public Usuario updateUsuario(Usuario usuario){
        if(usuario != null){
            return usuarioRepository.editarUsuario(usuario);
        }
        return null;
    }

    public String deleteUsuario(String correo){
        if(usuarioRepository.eliminarUsuario(correo)){
            return "Usuario eliminado exitosamente";
        }
        return "Usuario no encontrado";
    }
    

}
