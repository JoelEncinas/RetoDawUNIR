package seguridad.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import seguridad.model.entity.Tipos;
import seguridad.model.repository.TiposRepository;

@Service
public class TiposServiceImpl implements TiposService{
	
	@Autowired
	private TiposRepository tiposRepository;

	@Override
	public List<Tipos> findAll() {
		// TODO Auto-generated method stub
		return tiposRepository.findAll();
	}

	@Override
	public Tipos findById(int idTipo) {
		// TODO Auto-generated method stub
		return tiposRepository.findById(idTipo).orElse(null);
	}

	@Override
	public Tipos findByNombre(String nombre) {
		// TODO Auto-generated method stub
		return tiposRepository.findByNombre(nombre);
	}

	@Override
	public Tipos save(Tipos tipo) {
		// TODO Auto-generated method stub
		return tiposRepository.save(tipo);
	}

	@Override
	public void deleteById(int idTipo) {
		// TODO Auto-generated method stub
		tiposRepository.deleteById(idTipo);
		
	}

}
