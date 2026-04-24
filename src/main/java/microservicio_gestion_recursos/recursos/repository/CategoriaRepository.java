package microservicio_gestion_recursos.recursos.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import microservicio_gestion_recursos.recursos.model.Categoria;

@Repository

public class CategoriaRepository {  

     private List <Categoria> categorias = new ArrayList<>();

    public List<Categoria> listarCategorias(){
        return this.categorias;
    }

    public Categoria buscarPorId(Integer id){
        for (Categoria categoria : categorias) {
            if(categoria.getId() == id){
                return categoria;
            }
        }
        return null;
    }

    public Categoria guardarCategoria(Categoria categoria){
        this.categorias.add(categoria);
        return categoria;
    }

    public Categoria editarCategoria(Categoria categoria){
        for (Categoria c : categorias) {
            if(c.getId()== categoria.getId()){
                c.setCategoria(categoria.getCategoria());
                return c;
            }
            
        }
        return null;
        

    }

    public boolean eliminarCategoria(Integer id){
        return categorias.removeIf(categoria -> id.equals(categoria.getId()));
    }
    
}
