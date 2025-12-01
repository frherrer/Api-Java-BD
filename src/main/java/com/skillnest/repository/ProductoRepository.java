package com.skillnest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.skillnest.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
