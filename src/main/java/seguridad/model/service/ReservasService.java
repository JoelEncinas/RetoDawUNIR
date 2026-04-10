package seguridad.model.service;

import java.util.List;

import seguridad.model.entity.Reservas;

public interface ReservasService {
	
	List<Reservas> findAll();
	
	Reservas findById(int idReserva);
	
	List<Reservas> reservasPorUsuario(String username);
	
	String crearReserva(String username, int idEvento, int cantidad);
	
	public void cancelarReserva(int idReserva);

}
