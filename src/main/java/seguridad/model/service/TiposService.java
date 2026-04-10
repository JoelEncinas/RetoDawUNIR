package seguridad.model.service;

import java.util.List;

import seguridad.model.entity.Tipos;

public interface TiposService {
	
	List<Tipos> findAll();
	
	Tipos findById(int idTipo);
	
	Tipos findByNombre(String nombre);
	
	Tipos save(Tipos tipo);
	
	void deleteById(int idTipo);

}
