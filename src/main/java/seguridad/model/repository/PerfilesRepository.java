package seguridad.model.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import seguridad.model.entity.Perfiles;

public interface PerfilesRepository extends JpaRepository<Perfiles, Integer>{
	
	Perfiles findByNombre(String nombre);

}
