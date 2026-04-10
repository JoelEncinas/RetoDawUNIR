package seguridad.model.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import seguridad.model.entity.Usuarios;

public interface UsuariosRepository extends JpaRepository<Usuarios, String>{
	
	// He creado esto de abajo sin tener que escribirlo:
	
	//usuariosRepository.save(usuario);
	//usuariosRepository.findAll();
	//usuariosRepository.findById("admin");
	//usuariosRepository.deleteById("admin");
	
	//buscar por email
	Usuarios findByEmail(String email);

}
