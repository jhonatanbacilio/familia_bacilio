package cibertec.com.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import cibertec.com.model.OrderRequest;
import cibertec.com.dao.IOrderRequestDAO;
import cibertec.com.model.Cart;

import cibertec.com.model.Usuario;
import cibertec.com.service.ICartService;
import cibertec.com.service.IUsuarioService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private IOrderRequestDAO orderDao; // Esto permite usar .save() para las órdenes

	@Autowired
	private IUsuarioService usuarioService;
	
	@Autowired
	private PasswordEncoder contrasenaEncoder;

	@Autowired
	private ICartService cartService; // Nueva inyección para el carrito

	@GetMapping("/register")
	public String register() {
		return "register";
	}

	@Autowired
	private PasswordEncoder passwordEncoder; // Inyecta el encoder de tu SecurityConfig
	
	@PostMapping("/registrar")
	public ResponseEntity<?> registrarUsuario(@RequestBody Usuario usuario) {
	    // Aquí debe ir tu lógica para encriptar clave y guardar
	    return new ResponseEntity<>(usuarioService.saveUsuario(usuario), HttpStatus.CREATED);
	}

	@PostMapping("/saveUsuario")
	public String saveUser(@ModelAttribute Usuario user) {
	    // 1. Encriptar la contraseña (¡Esto es lo que falta en tu BD!)
	    String passwordEncriptada = passwordEncoder.encode(user.getContrasena());
	    user.setContrasena(passwordEncriptada);
	    
	    user.setRol("ROLE_USER");
	    
	    // 2. Cambia .save(user) por .saveUser(user) para quitar el error rojo
	    usuarioService.saveUsuario(user); 
	    
	    return "redirect:/login";
	}

	// --- MÉTODOS DEL CARRITO (Shopping Cart) ---

	@GetMapping("/addCart")
	public String addToCart(@RequestParam Integer pid, @RequestParam Integer uid, HttpSession session) {
		// En el proyecto anterior, uid es el ID del usuario logueado
		Cart saveCart = cartService.saveCart(pid, uid);

		if (saveCart != null) {
			session.setAttribute("succMsg", "Producto añadido al carrito");
		} else {
			session.setAttribute("errorMsg", "Error al añadir al carrito");
		}
		return "redirect:/product/" + pid;
	}

	@GetMapping("/cart")
	public String loadCartPage(Model m, HttpSession session) {
		// Por ahora usamos un ID fijo (1) hasta que configuremos Spring Security
		Integer userId = 1; 
		List<Cart> carts = cartService.getCartsByUser(userId);
		m.addAttribute("carts", carts);
		
		if (carts.size() > 0) {
			Double totalOrderPrice = carts.get(carts.size() - 1).getPrecioTotal();
			m.addAttribute("totalOrderPrice", totalOrderPrice);
		} else {
			m.addAttribute("totalOrderPrice", 0.0);
		}
		
		return "user/cart";
	}
	@GetMapping("/cartQuantityUpdate")
	public String updateCartQuantity(@RequestParam String sy, @RequestParam Integer cid) {
	    cartService.updateQuantity(sy, cid);
	    return "redirect:/user/cart";
	}

	@GetMapping("/removeCart")
	public String removeCart(@RequestParam Integer cid) {
	    cartService.removeProductFromCart(cid);
	    return "redirect:/user/cart";
	}
	@GetMapping("/orders")
	public String loadOrderPage(Model m) {
	    Integer userId = 1; // Usuario simulado
	    List<Cart> carts = cartService.getCartsByUser(userId);
	    
	    Double totalOrderPrice = 0.0;
	    for (Cart c : carts) {
	        totalOrderPrice += (c.getProduct().getPrecioDescuento() * c.getCantidad());
	    }
	    
	    m.addAttribute("carts", carts);
	    m.addAttribute("totalPrice", totalOrderPrice);
	    return "user/order";
	}
	@PostMapping("/save-order")
	public String saveOrder(@ModelAttribute OrderRequest order, HttpSession session) {
	    // 1. Obtener el usuario actual (simulado con ID 1 por ahora)
	    Integer userId = 1; 
	    Usuario user = usuarioService.getUserById(userId);
	    
	    // 2. Vincular la orden con el usuario y guardar en BD
	    order.setUser(user);
	    orderDao.save(order); // Aquí se guarda físicamente en MySQL
	    
	    // 3. Opcional: Lógica para vaciar el carrito después de comprar
	    // cartService.clearCart(userId); 
	    
	    session.setAttribute("succMsg", "¡Pedido realizado con éxito!");
	    return "user/success"; 
	}
}