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

import seguridad.model.entity.Usuarios;
import seguridad.model.service.UsuariosService;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuariosRestController {
	
	@Autowired
	private UsuariosService usuariosService;
	
	@GetMapping("/")
	ResponseEntity<?> listarTodos(){
		return ResponseEntity.ok(usuariosService.findAll());
	}
	
	@GetMapping("/{username}")
	ResponseEntity<?> buscarUno(@PathVariable String username){
		Usuarios usuario = usuariosService.findById(username);
		
		if (usuario != null) {
			return ResponseEntity.ok(usuario);
		}
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/email/{email}")
	ResponseEntity<?> buscarPorEmail(@PathVariable String email){
		Usuarios usuario = usuariosService.findByEmail(email);
		
		if (usuario != null) {
			return ResponseEntity.ok(usuario);
		}
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping("/")
	ResponseEntity<?> createOne(@RequestBody Usuarios usuario){
		return ResponseEntity.status(201).body(usuariosService.save(usuario));
	}
	
	@PutMapping("/{username}")
	ResponseEntity<?> updateOne(@PathVariable String username, @RequestBody Usuarios usuario){
		Usuarios usuarioExistente = usuariosService.findById(username);
		
		if (usuario != null) {
			usuarioExistente.setPassword(usuario.getPassword());
			usuarioExistente.setEmail(usuario.getEmail());
			usuarioExistente.setNombre(usuario.getNombre());
			usuarioExistente.setApellidos(usuario.getApellidos());
			usuarioExistente.setDireccion(usuario.getDireccion());
			usuarioExistente.setEnabled(usuario.getEnabled());
			usuarioExistente.setFechaRegistro(usuario.getFechaRegistro());
			usuarioExistente.setPerfiles(usuario.getPerfiles());
			
			return ResponseEntity.status(200).body(usuariosService.save(usuarioExistente));
		}
		return ResponseEntity.notFound().build();
	}
	
	@DeleteMapping("/{username}")
	ResponseEntity<?> deleteOne(@PathVariable String username){
		Usuarios usuario = usuariosService.findById(username);
		
		if (usuario != null) {
			usuariosService.deleteById(username);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

}
