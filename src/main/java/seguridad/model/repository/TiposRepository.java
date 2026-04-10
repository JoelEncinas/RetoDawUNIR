package seguridad.model.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import seguridad.model.entity.Tipos;

public interface TiposRepository extends JpaRepository<Tipos, Integer>{
	
	Tipos findByNombre(String nombre);

}
