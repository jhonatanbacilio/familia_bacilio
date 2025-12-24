package cibertec.com.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cibertec.com.model.Categoria;

@Repository
public interface ICategoriaDAO extends JpaRepository<Categoria, Integer> {
}