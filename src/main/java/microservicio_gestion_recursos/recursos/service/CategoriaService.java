package microservicio_gestion_recursos.recursos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import microservicio_gestion_recursos.recursos.model.Categoria;
import microservicio_gestion_recursos.recursos.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> obtenerTodasLasCategorias(){
        return categoriaRepository.listarCategorias();
    }

    public Categoria getCategoriaById(Integer id){
        if(id != null){
            return categoriaRepository.buscarPorId(id);
        }
        return null;
    }

    public Categoria saveCategoria(Categoria categoria){
        if(categoriaRepository.buscarPorId(categoria.getId()) == null){
            return categoriaRepository.guardarCategoria(categoria);
        }
        return null;
    }

    public Categoria updateCategoria(Categoria categoria){
        if(categoria != null){
            return categoriaRepository.editarCategoria(categoria);
        }
        return null;
    }

    public String deleteCategoria(Integer id){
        if(categoriaRepository.eliminarCategoria(id)){
            return "Categoria eliminada exitosamente";
        }
        return "Categoria no encontrada";
    }



    
}
