package cibertec.com.service;

import java.util.List;

import cibertec.com.model.Categoria;

public interface ICategoriaService {
	    // Solo definimos qué queremos hacer
	    public Categoria saveCategoria(Categoria categoria);
	    public List<Categoria> getAllCategorias();
	}