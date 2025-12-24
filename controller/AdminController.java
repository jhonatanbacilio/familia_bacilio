package cibertec.com.controller;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Importación correcta para Model
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import cibertec.com.model.Categoria;
import cibertec.com.model.Producto;
import cibertec.com.service.ICategoriaService;
import cibertec.com.service.IProductoService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {

	// Estas inyecciones eliminan los errores "cannot be resolved"
	@Autowired
	private ICategoriaService categoriaService;

	@Autowired
	private IProductoService productoService;

	@GetMapping("/")
	public String index() {
		return "admin/index";
	}

	/* --- LÓGICA DE CATEGORÍAS --- */

	@GetMapping("/addCategory")
	public String addCategory() {
		return "admin/add_category";
	}

	@PostMapping("/saveCategory")
	public String saveCategory(@ModelAttribute Categoria categoria, @RequestParam("file") MultipartFile file,
			HttpSession session) throws Exception {

		String imageName = file != null ? file.getOriginalFilename() : "default.png";
		categoria.setNombreImagen(imageName);

		Categoria saveCategory = categoriaService.saveCategoria(categoria);

		if (saveCategory != null) {
			File saveFile = new ClassPathResource("static/img").getFile();
			Path path = Paths.get(saveFile.getAbsolutePath() + File.separator + "category_img" + File.separator
					+ file.getOriginalFilename());
			Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
			session.setAttribute("succMsg", "Categoría guardada con éxito");
		} else {
			session.setAttribute("errorMsg", "Error en el servidor");
		}
		return "redirect:/admin/addCategory";
	}

	@GetMapping("/categories")
	public String loadCategories(Model m) {
		m.addAttribute("categorys", categoriaService.getAllCategorias());
		return "admin/categories";
	}

	/* --- LÓGICA DE PRODUCTOS --- */

	@GetMapping("/addProduct")
	public String loadAddProduct(Model m) {
		m.addAttribute("categories", categoriaService.getAllCategorias());
		return "admin/add_product";
	}
	@GetMapping("/products")
	public String loadProducts(Model m) {
	    m.addAttribute("products", productoService.getAllProductos());
	    return "admin/products";
	}

	@PostMapping("/saveProduct")
	public String saveProduct(@ModelAttribute Producto producto, @RequestParam("file") MultipartFile file,
			HttpSession session) throws Exception {

		String imageName = file.isEmpty() ? "default.png" : file.getOriginalFilename();
		producto.setImagen(imageName);
		producto.setDescuento(0);
		producto.setPrecioDescuento(producto.getPrecio());

		Producto saveProducto = productoService.saveProducto(producto);

		if (saveProducto != null) {
			File saveFile = new ClassPathResource("static/img").getFile();
			Path path = Paths.get(saveFile.getAbsolutePath() + File.separator + "product_img" + File.separator
					+ file.getOriginalFilename());
			Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
			session.setAttribute("succMsg", "Producto guardado correctamente");
		} else {
			session.setAttribute("errorMsg", "Error al guardar producto");
		}
		return "redirect:/admin/addProduct";
	}
}