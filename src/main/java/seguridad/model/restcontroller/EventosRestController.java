package seguridad.model.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import seguridad.model.entity.Destacado;
import seguridad.model.entity.Estado;
import seguridad.model.entity.Eventos;
import seguridad.model.service.EventosService;

@RestController
@RequestMapping("/eventos")
@CrossOrigin(origins = "*")
public class EventosRestController {
	
	@Autowired
	private EventosService eventosService;
	
	@GetMapping("/")
	ResponseEntity<?> listarTodos(){
		return ResponseEntity.ok(eventosService.findAll());
	}
	
	@GetMapping("/{idEvento}")
	ResponseEntity<?> buscarUno(@PathVariable int idEvento){
		Eventos evento = eventosService.findById(idEvento);
		
		if (evento != null) {
			return ResponseEntity.ok(evento);
		}
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping("/")
	ResponseEntity<?> createOne(@RequestBody Eventos evento){
		return ResponseEntity.status(201).body(eventosService.save(evento));
	}
	
	@PutMapping("/{idEvento}")
	ResponseEntity<?> updateOne(@PathVariable int idEvento, @RequestBody Eventos evento){
		Eventos eventoExistente = eventosService.findById(idEvento);
		
		if (eventoExistente != null) {
			eventoExistente.setNombre(evento.getNombre());
			eventoExistente.setDescripcion(evento.getDescripcion());
			eventoExistente.setFechaInicio(evento.getFechaInicio());
			eventoExistente.setDuracion(evento.getDuracion());
			eventoExistente.setDireccion(evento.getDireccion());
			eventoExistente.setAforoMaximo(evento.getAforoMaximo());
			eventoExistente.setPrecio(evento.getPrecio());
			eventoExistente.setEstado(evento.getEstado());
			eventoExistente.setDestacado(evento.getDestacado());
			eventoExistente.setTipos(evento.getTipos());
			eventoExistente.setMinimoAsistencia(evento.getMinimoAsistencia());
			
			return ResponseEntity.status(200).body(eventosService.save(eventoExistente));
		}
		return ResponseEntity.notFound().build();
	}
	
	@DeleteMapping("/{idEvento}")
	ResponseEntity<?> delete(@PathVariable int idEvento){
		Eventos evento = eventosService.findById(idEvento);
		
		if (evento != null) {
			eventosService.deleteById(idEvento);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/estado/{estado}")
	ResponseEntity<?> buscarPorEstado(@PathVariable Estado estado){
		return ResponseEntity.ok(eventosService.eventosPorEstado(estado));
	}
	
	@GetMapping("/destacado/{destacado}")
	ResponseEntity<?> buscarDestacados(@PathVariable Destacado destacado){
		return ResponseEntity.ok(eventosService.eventosDestacados(destacado));
	}
	
	@GetMapping("/tipo/{idTipo}")
	ResponseEntity<?> buscarPorTipo(@PathVariable int idTipo){
		return ResponseEntity.ok(eventosService.eventosPortipo(idTipo));
	}

}
