package cibertec.com.service;

import java.util.List;
import cibertec.com.model.Cart;

public interface ICartService {
    public Cart saveCart(Integer productId, Integer userId);
    public List<Cart> getCartsByUser(Integer userId);
    public void updateQuantity(String sy, Integer cid);
    public void removeProductFromCart(Integer cid);
}