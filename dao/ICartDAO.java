package cibertec.com.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import cibertec.com.model.Cart;

public interface ICartDAO extends JpaRepository<Cart, Integer> {
    // Busca los productos del carrito de un usuario específico
    public List<Cart> findByUserId(Integer userId);
    
    // Verifica si un producto ya está en el carrito de un usuario
    public Cart findByProductIdAndUserId(Integer productId, Integer userId);
}