package seguridad.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import seguridad.model.entity.Perfiles;
import seguridad.model.repository.PerfilesRepository;

@Service
public class PerfilesServiceImpl implements PerfilesService{
	
	@Autowired
	private PerfilesRepository perfilesRepository;

	@Override
	public List<Perfiles> findAll() {
		// TODO Auto-generated method stub
		return perfilesRepository.findAll();
	}

	@Override
	public Perfiles findById(int idPerfil) {
		// TODO Auto-generated method stub
		return perfilesRepository.findById(idPerfil).orElse(null);
	}

	@Override
	public Perfiles findByNombre(String nombre) {
		// TODO Auto-generated method stub
		return perfilesRepository.findByNombre(nombre);
	}

	@Override
	public Perfiles save(Perfiles perfil) {
		// TODO Auto-generated method stub
		return perfilesRepository.save(perfil);
	}

	@Override
	public void deleteById(int idPerfil) {
		// TODO Auto-generated method stub
		perfilesRepository.deleteById(idPerfil);
		
	}

}
