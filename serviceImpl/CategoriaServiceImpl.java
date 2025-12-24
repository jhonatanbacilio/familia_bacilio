package cibertec.com.serviceImpl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cibertec.com.dao.ICategoriaDAO; // Asegúrate de tener esta interfaz en el paquete dao
import cibertec.com.model.Categoria;
import cibertec.com.service.ICategoriaService;

@Service
public class CategoriaServiceImpl implements ICategoriaService {

    @Autowired
    private ICategoriaDAO categoriaDao;

    @Override
    public Categoria saveCategoria(Categoria categoria) {
        // Aquí se usa el save del JpaRepository para guardar en MySQL
        return categoriaDao.save(categoria);
    }

    @Override
    public List<Categoria> getAllCategorias() {
        return categoriaDao.findAll();
    }
}