package cibertec.com.serviceImpl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cibertec.com.dao.IProductoDAO;
import cibertec.com.model.Producto;
import cibertec.com.service.IProductoService;

@Service
public class ProductoServiceImpl implements IProductoService {

    @Autowired
    private IProductoDAO productoDao;

    @Override
    public Producto saveProducto(Producto producto) {
        return productoDao.save(producto);
    }

    @Override
    public List<Producto> getAllProductos() {
        return productoDao.findAll();
    }

    // Implementación del nuevo método
    @Override
    public Producto getProductoById(Integer id) {
        return productoDao.findById(id).orElse(null);
    }
}