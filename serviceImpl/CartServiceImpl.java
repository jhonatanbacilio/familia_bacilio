package cibertec.com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cibertec.com.dao.ICartDAO;
import cibertec.com.dao.IProductoDAO;
import cibertec.com.dao.IUsuarioDAO;
import cibertec.com.model.Cart;
import cibertec.com.model.Producto;
import cibertec.com.model.Usuario;
import cibertec.com.service.ICartService;

@Service
public class CartServiceImpl implements ICartService {
    @Autowired
    private ICartDAO cartDao;
    @Autowired
    private IUsuarioDAO usuarioDao;
    @Autowired
    private IProductoDAO productoDao;

    @Override
    public Cart saveCart(Integer productId, Integer userId) {
        Usuario user = usuarioDao.findById(userId).get();
        Producto product = productoDao.findById(productId).get();
        
        Cart cartStatus = cartDao.findByProductIdAndUserId(productId, userId);
        Cart cart = null;

        if (cartStatus == null) {
            cart = new Cart();
            cart.setProduct(product);
            cart.setUser(user);
            cart.setCantidad(1);
            cart.setPrecioTotal(product.getPrecioDescuento());
        } else {
            cart = cartStatus;
            cart.setCantidad(cart.getCantidad() + 1);
            cart.setPrecioTotal(cart.getCantidad() * cart.getProduct().getPrecioDescuento());
        }
        return cartDao.save(cart);
    }

    @Override
    public List<Cart> getCartsByUser(Integer userId) {
        return cartDao.findByUserId(userId);
    }
    @Override
    public void updateQuantity(String sy, Integer cid) {
        Cart cart = cartDao.findById(cid).get();
        int quantity;

        if (sy.equalsIgnoreCase("de")) { // "de" por decrease (disminuir)
            quantity = cart.getCantidad() - 1;
            if (quantity <= 0) {
                cartDao.delete(cart);
            } else {
                cart.setCantidad(quantity);
                cartDao.save(cart);
            }
        } else { // "in" por increase (aumentar)
            quantity = cart.getCantidad() + 1;
            cart.setCantidad(quantity);
            cartDao.save(cart);
        }
    }

    @Override
    public void removeProductFromCart(Integer cid) {
        Cart cart = cartDao.findById(cid).get();
        if (cart != null) {
            cartDao.delete(cart);
        }
    }
}