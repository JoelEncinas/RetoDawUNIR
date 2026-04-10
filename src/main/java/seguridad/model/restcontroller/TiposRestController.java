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

import seguridad.model.entity.Tipos;
import seguridad.model.service.TiposService;

@RestController
@RequestMapping("/tipos")
@CrossOrigin(origins = "*")
public class TiposRestController {
	
	@Autowired
	private TiposService tiposService;
	
	@GetMapping("/")
	ResponseEntity<?> listarTodos(){
		return ResponseEntity.ok(tiposService.findAll());
	}
	
	@GetMapping("/{idTipo}")
	ResponseEntity<?> buscarUno(@PathVariable int idTipo){
		Tipos tipo = tiposService.findById(idTipo);
		
		if (tipo != null) {
			return ResponseEntity.ok(tipo);
		}
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/nombre/{nombre}")
	ResponseEntity<?> buscarPorNombre(@PathVariable String nombre){
		Tipos tipo = tiposService.findByNombre(nombre);
		
		if (tipo != null) {
			return ResponseEntity.ok(tipo);
			
		
		}
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping("/")
	ResponseEntity<?> crearUno(@RequestBody Tipos tipo){
		return ResponseEntity.status(201).body(tiposService.save(tipo));
	}
	
	@PutMapping("/{idTipo}")
	ResponseEntity<?> updateOne(@PathVariable int idTipo, @RequestBody Tipos tipo){
		Tipos tipoExistente = tiposService.findById(idTipo);
		
		if (tipoExistente != null) {
			tipoExistente.setNombre(tipo.getNombre());
			tipoExistente.setDescripcion(tipo.getDescripcion());
			return ResponseEntity.status(200).body(tiposService.save(tipoExistente));
		}
		return ResponseEntity.notFound().build();
	}
	
	@DeleteMapping("/{idTipo}")
	ResponseEntity<?> delete(@PathVariable int idTipo){
		Tipos tipo = tiposService.findById(idTipo);
		
		if (tipo != null) {
			tiposService.deleteById(idTipo);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
	

}
