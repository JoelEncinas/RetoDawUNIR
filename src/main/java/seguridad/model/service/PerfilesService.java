package seguridad.model.service;

import java.util.List;

import seguridad.model.entity.Perfiles;

public interface PerfilesService {
	
	List<Perfiles> findAll();
	
	Perfiles findById(int idPerfil);
	
	Perfiles findByNombre(String nombre);
	
	Perfiles save(Perfiles perfil);
	
	void deleteById(int idPerfil);

}
