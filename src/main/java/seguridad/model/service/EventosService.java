package seguridad.model.service;

import java.util.List;

import seguridad.model.entity.Destacado;
import seguridad.model.entity.Estado;
import seguridad.model.entity.Eventos;

public interface EventosService {
	
	List<Eventos> findAll();
	
	Eventos findById(int idEvento);
	
	List<Eventos> eventosPorEstado(Estado estado);
	
	List<Eventos> eventosDestacados(Destacado destacado);
	
	List<Eventos> eventosPortipo(int idTipo);
	
	Eventos save (Eventos evento);
	
	void deleteById (int idEvento);
	


}
