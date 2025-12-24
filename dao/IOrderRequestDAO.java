package cibertec.com.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import cibertec.com.model.OrderRequest;

public interface IOrderRequestDAO extends JpaRepository<OrderRequest, Integer> {
    // Aquí se pueden agregar consultas personalizadas por usuario luego
}