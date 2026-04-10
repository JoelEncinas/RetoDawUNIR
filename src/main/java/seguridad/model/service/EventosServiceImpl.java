package seguridad.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import seguridad.model.entity.Destacado;
import seguridad.model.entity.Estado;
import seguridad.model.entity.Eventos;
import seguridad.model.repository.EventosRepository;


@Service
public class EventosServiceImpl implements EventosService{

  
	
	@Autowired
	private EventosRepository eventosRepository;

   

	@Override
	public List<Eventos> findAll() {
		// TODO Auto-generated method stub
		return eventosRepository.findAll();
	}

	@Override
	public Eventos findById(int idEvento) {
		// TODO Auto-generated method stub
		return eventosRepository.findById(idEvento).orElse(null);
	}

	@Override
	public List<Eventos> eventosPorEstado(Estado estado) {
		// TODO Auto-generated method stub
		return eventosRepository.findByEstado(estado);
	}

	@Override
	public List<Eventos> eventosDestacados(Destacado destacado) {
		// TODO Auto-generated method stub
		return eventosRepository.findByDestacado(destacado);
	}

	@Override
	public List<Eventos> eventosPortipo(int idTipo) {
		// TODO Auto-generated method stub
		return eventosRepository.findByTipoIdTipo(idTipo);
	}

	@Override
	public Eventos save(Eventos evento) {
		// TODO Auto-generated method stub
		return eventosRepository.save(evento);
	}

	@Override
	public void deleteById(int idEvento) {
		// TODO Auto-generated method stub
		eventosRepository.deleteById(idEvento);
		
	}



}
