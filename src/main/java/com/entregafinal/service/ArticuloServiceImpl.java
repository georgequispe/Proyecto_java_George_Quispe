
package com.entregafinal.service;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entregafinal.model.Articulo;
import com.entregafinal.repository.ArticuloRepository;

import java.util.List;

@Service 
public class ArticuloServiceImpl implements ArticuloService {

    private final ArticuloRepository articuloRepository;

    @Autowired
    public ArticuloServiceImpl(ArticuloRepository articuloRepository) {
        this.articuloRepository = articuloRepository;
    }

    public List<Articulo> listarArticulos() {
        return articuloRepository.findAll();
    }

    public Articulo obtenerArticuloPorId(Long id) {
        return articuloRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Artículo no encontrado con ID: " + id));
    }
    public Articulo guardarArticulo(Articulo articulo) {
        return articuloRepository.save(articulo);
    }

    public Articulo actualizarArticulo(Long id, Articulo articulo) {        
        obtenerArticuloPorId(id);
        articulo.setId(id);
        return articuloRepository.save(articulo);
    }

    public void eliminarArticulo(Long id) {        
        obtenerArticuloPorId(id);
        articuloRepository.deleteById(id);
    }
}
