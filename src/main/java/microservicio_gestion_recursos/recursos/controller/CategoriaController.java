package microservicio_gestion_recursos.recursos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import microservicio_gestion_recursos.recursos.model.Categoria;
import microservicio_gestion_recursos.recursos.service.CategoriaService;

@RestController
@RequestMapping("/api/v1/categorias")

public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public List<Categoria> todasLasCategorias(){
        return categoriaService.obtenerTodasLasCategorias();
    }

    @GetMapping("/{id}")
    public Categoria obtenerCategoriaPorId(@PathVariable Integer id){
        return categoriaService.getCategoriaById(id);
    }

    @PostMapping
    public Categoria agregarCategoria(@RequestBody Categoria categoria){
        return categoriaService.saveCategoria(categoria);
    }

    @PutMapping
    public Categoria editarCategoria(@RequestBody Categoria categoria){
        return categoriaService.updateCategoria(categoria);
    }

    @DeleteMapping("{id}")
    public String eliminarCategoria(@PathVariable Integer id){
        return categoriaService.deleteCategoria(id);
    }


    
}
