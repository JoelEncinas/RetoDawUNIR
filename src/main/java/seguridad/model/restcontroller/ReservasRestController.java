package seguridad.model.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import seguridad.model.entity.Reservas;

import seguridad.model.service.ReservasService;

@RestController
@RequestMapping("/reservas")
@CrossOrigin(origins = "*")
public class ReservasRestController {
	
	@Autowired
	private ReservasService reservasService;
	
	@GetMapping("/")
	ResponseEntity<?> listarTodas(){
		return ResponseEntity.ok(reservasService.findAll());
	}
	
	@GetMapping("/{idReserva}")
	ResponseEntity<?> buscarUno(@PathVariable int idReserva){
		Reservas reserva = reservasService.findById(idReserva);
			
			if (reserva != null) {
				return ResponseEntity.ok(reserva);
			}
			return ResponseEntity.notFound().build();
		}
	
	@GetMapping("/usuario/{username}")
	ResponseEntity<?> reservasPorUsuario(@PathVariable String username){
		return ResponseEntity.ok(reservasService.reservasPorUsuario(username));
	}
	
	@PostMapping("/")
	ResponseEntity<?> crearReserva(
			@RequestParam String username,
			@RequestParam int idEvento,
			@RequestParam int cantidad){
		String mensaje = reservasService.crearReserva(username, idEvento, cantidad);
		
		if (mensaje.equals("Reserva realizada correctamente")) {
			return ResponseEntity.status(201).body(mensaje);
		}
		return ResponseEntity.badRequest().body(mensaje);
	}
	
	@DeleteMapping("/{idReserva}")
	ResponseEntity<?> cancelarReserva(@PathVariable int idReserva){
		Reservas reserva = reservasService.findById(idReserva);
		
		if (reserva != null) {
			reservasService.cancelarReserva(idReserva);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
	

}
