package seguridad.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import seguridad.model.entity.Destacado;
import seguridad.model.entity.Estado;
import seguridad.model.entity.Eventos;

public interface EventosRepository extends JpaRepository<Eventos, Integer>{
	
	public List<Eventos> findByEstado(Estado estado);
	
	public List<Eventos> findByDestacado(Destacado destacado);
	
	public List<Eventos> findByTipoIdTipo(int idTipo);

}
