package seguridad.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import seguridad.model.entity.Reservas;

public interface ReservasRepository extends JpaRepository<Reservas, Integer>{
	
	// reservas por usuario
	public List<Reservas> findByUsuarioUsername(String username);
	
	// reservas por evento
	public List<Reservas> findByEventoIdEvento(int idEvento);

}
