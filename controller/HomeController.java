package cibertec.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import cibertec.com.model.Producto;
import cibertec.com.model.Usuario;
import cibertec.com.service.ICategoriaService;
import cibertec.com.service.IProductoService;

@Controller
public class HomeController {
	
	@Autowired
	private ICategoriaService categoriaService;

	@Autowired
	private IProductoService productoService;
	
	@GetMapping("/product/{id}")
	public String product(@PathVariable int id, Model m) {
	    // Buscamos el producto por ID usando el servicio
	    Producto productById = productoService.getProductoById(id);
	    m.addAttribute("product", productById);
	    return "view_product"; // Nombre del archivo HTML que crearemos
	}

	@GetMapping("/")
	public String index(Model m) {
	    // Traemos los datos para mostrarlos en el Home
	    m.addAttribute("categorias", categoriaService.getAllCategorias());
	    m.addAttribute("productos", productoService.getAllProductos());
	    return "index";
	}

   
	@GetMapping("/login")
	public String login(@RequestParam(value = "error", required = false) String error, Model m) {
	    if (error != null) {
	        m.addAttribute("errorMsg", "Correo o contraseña incorrectos.");
	    }
	    return "login";
	}
    
    
   
    @GetMapping("/register") // Sin el "/user"
    public String showRegistrationForm(Model m) {
        m.addAttribute("user", new Usuario()); 
        return "register"; 
    }

    @GetMapping("/productos")
    public String productos() {
        return "product"; // Esto buscará product.html en templates
    }
}