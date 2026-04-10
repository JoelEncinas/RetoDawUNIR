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

import seguridad.model.entity.Perfiles;
import seguridad.model.service.PerfilesService;

@RestController
@RequestMapping("/perfiles")
@CrossOrigin(origins = "*")
public class PerfilesRestController {
	
	@Autowired 
	private PerfilesService perfilesService;
	
	@GetMapping("/")
	ResponseEntity<?> listarTodos(){
		return ResponseEntity.ok(perfilesService.findAll());
	}
	
	@GetMapping("/{idPerfil}")
	ResponseEntity<?> buscarUno(@PathVariable int idPerfil){
		Perfiles perfil = perfilesService.findById(idPerfil);
		
		if (perfil != null) {
			return ResponseEntity.ok(perfil);
		}
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/nombre/{nombre}")
	ResponseEntity<?> buscarPorNombre(@PathVariable String nombre){
		Perfiles perfil = perfilesService.findByNombre(nombre);
		
		if (perfil != null) {
			return ResponseEntity.ok(perfil);
		}
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping("/")
	ResponseEntity<?> createOne(@RequestBody Perfiles perfil){
		return ResponseEntity.status(201).body(perfilesService.save(perfil));
	}
	
	@PutMapping("/{idPerfil}")
	ResponseEntity<?> updateOne(@PathVariable int idPerfil, @RequestBody Perfiles perfil){
		Perfiles perfilExistente = perfilesService.findById(idPerfil);
		
		if (perfilExistente != null) {
			perfilExistente.setNombre(perfil.getNombre());
			return ResponseEntity.status(200).body(perfilesService.save(perfilExistente));
		}
		return ResponseEntity.notFound().build();
	}
	
	@DeleteMapping("/{idPerfil}")
	ResponseEntity<?> deletetOne(@PathVariable int idPerfil){
		Perfiles perfil = perfilesService.findById(idPerfil);
		
		if (perfil != null) {
			perfilesService.deleteById(idPerfil);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

}
