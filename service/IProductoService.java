package cibertec.com.service;

import java.util.List;
import cibertec.com.model.Producto;

public interface IProductoService {
    public Producto saveProducto(Producto producto);
    public List<Producto> getAllProductos();
    // Nuevo método para la vista de detalle
    public Producto getProductoById(Integer id); 
}