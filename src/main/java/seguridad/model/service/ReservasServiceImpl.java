package seguridad.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import seguridad.model.entity.Eventos;
import seguridad.model.entity.Reservas;
import seguridad.model.entity.Usuarios;
import seguridad.model.repository.EventosRepository;
import seguridad.model.repository.ReservasRepository;
import seguridad.model.repository.UsuariosRepository;
@Service
public class ReservasServiceImpl implements ReservasService{
	
	@Autowired
	private ReservasRepository reservasRepository;
	
	@Autowired
	private EventosRepository eventosRepository;
	
	@Autowired
	private UsuariosRepository usuariosRepository;

	
	
	@Override
	public List<Reservas> findAll() {
		// TODO Auto-generated method stub
		return reservasRepository.findAll();
	}

	@Override
	public Reservas findById(int idReserva) {
		// TODO Auto-generated method stub
		return reservasRepository.findById(idReserva).orElse(null);
	}
	
	@Override
	public List<Reservas> reservasPorUsuario(String username) {
		// TODO Auto-generated method stub
		return reservasRepository.findByUsuarioUsername(username);
	}

	@Override
	public String crearReserva(String username, int idEvento, int cantidad) {
		
		Usuarios usuario = usuariosRepository.findById(username).orElse(null);
		Eventos evento = eventosRepository.findById(idEvento).orElse(null);
		
		if (usuario == null || evento == null) {
			return "Usuario o evento no encontrado";
		}
		
		if (cantidad > 10) {
			return "No puedes reservar más de 10 plazas";
		}
		
		int plazasOcupadas = 0;
		List<Reservas> reservasEvento = reservasRepository.findByEventoIdEvento(idEvento);
		
		for (Reservas r : reservasEvento) {
			plazasOcupadas += r.getCantidad();
		}
		
		int plazasDisponibles = evento.getAforoMaximo() - plazasOcupadas;
		
		if (cantidad > plazasDisponibles) {
			return "No hay suficientes plazas disponibles";
		}
		
		Reservas reserva = new Reservas();
		reserva.setUsuarios(usuario);
		reserva.setEventos(evento);
		reserva.setCantidad(cantidad);
		reserva.setPrecioVenta(evento.getPrecio());
		
		reservasRepository.save(reserva);
		
		return "Reserva realizada correctamente";
	}

	@Override
	public void cancelarReserva(int idReserva) {
		reservasRepository.deleteById(idReserva);
		
	}



}
