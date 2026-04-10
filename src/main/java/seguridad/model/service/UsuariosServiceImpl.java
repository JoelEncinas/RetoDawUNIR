package seguridad.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import seguridad.model.entity.Usuarios;
import seguridad.model.repository.UsuariosRepository;

@Service
public class UsuariosServiceImpl implements UsuariosService{
	
	@Autowired
	private UsuariosRepository usuariosRepository;

	@Override
	public List<Usuarios> findAll() {
		// TODO Auto-generated method stub
		return usuariosRepository.findAll();
	}

	@Override
	public Usuarios findById(String username) {
		// TODO Auto-generated method stub
		return usuariosRepository.findById(username).orElse(null);
	}

	@Override
	public Usuarios findByEmail(String email) {
		// TODO Auto-generated method stub
		return usuariosRepository.findByEmail(email);
	}

	@Override
	public Usuarios save(Usuarios usuario) {
		// TODO Auto-generated method stub
		return usuariosRepository.save(usuario);
	}

	@Override
	public void deleteById(String username) {
		// TODO Auto-generated method stub
		usuariosRepository.deleteById(username);
		
	}

}
