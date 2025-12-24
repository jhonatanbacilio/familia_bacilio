package cibertec.com.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cibertec.com.model.Producto;

@Repository
public interface IProductoDAO extends JpaRepository<Producto, Integer> {
}