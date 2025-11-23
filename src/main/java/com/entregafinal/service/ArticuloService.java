
package com.entregafinal.service;

import java.util.List;

import com.entregafinal.model.Articulo;

// Interfaz que define el contrato del servicio
public interface ArticuloService {
    List<Articulo> listarArticulos();
    //Optional<Articulo> obtenerArticuloPorId(Long id);
    Articulo obtenerArticuloPorId(Long id);
    Articulo guardarArticulo(Articulo articulo);
    Articulo actualizarArticulo(Long id, Articulo articulo);
    void eliminarArticulo(Long id);
}
