package com.skillnest.service;

import com.skillnest.model.Producto;
import java.util.List;

public interface ProductoService {
	List<Producto> listarTodos();

	Producto buscarPorId(Long id);

	Producto guardar(Producto producto);

	Producto actualizar(Long id, Producto producto);

	void eliminar(Long id);
}
