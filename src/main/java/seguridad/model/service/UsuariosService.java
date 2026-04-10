package seguridad.model.service;

import java.util.List;

import seguridad.model.entity.Usuarios;

public interface UsuariosService {
	
	List<Usuarios> findAll();
	
	Usuarios findById(String username);
	
	Usuarios findByEmail(String email);
	
	Usuarios save(Usuarios usuario);
	
	void deleteById(String username);

}
