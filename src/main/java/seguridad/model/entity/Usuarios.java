package seguridad.model.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "usuarios")
public class Usuarios implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "email")
    private String email;

    private String nombre;
    private String apellidos;
    private String direccion;
    private int enabled;
    private LocalDate fechaRegistro;

    @ManyToMany
    @JoinTable(
        name = "usuario_perfiles",
        joinColumns = @JoinColumn(name = "username"),
        inverseJoinColumns = @JoinColumn(name = "id_perfil")
    )
    private List<Perfiles> perfiles;

    

    public Usuarios(String username, String password, String email, String nombre, String apellidos, String direccion,
                    int enabled, LocalDate fechaRegistro) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.enabled = enabled;
        this.fechaRegistro = fechaRegistro;
    }

	public Usuarios() {
		super();
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public int getEnabled() {
		return enabled;
	}

	public void setEnabled(int enabled) {
		this.enabled = enabled;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public List<Perfiles> getPerfiles() {
		return perfiles;
	}

	public void setPerfiles(List<Perfiles> perfiles) {
		this.perfiles = perfiles;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Usuarios(String username, String password, String email, String nombre, String apellidos, String direccion,
			int enabled, LocalDate fechaRegistro, List<Perfiles> perfiles) {
		super();
		this.username = username;
		this.password = password;
		this.email = email;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.direccion = direccion;
		this.enabled = enabled;
		this.fechaRegistro = fechaRegistro;
		this.perfiles = perfiles;
	}

	@Override
	public int hashCode() {
		return Objects.hash(username);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Usuarios))
			return false;
		Usuarios other = (Usuarios) obj;
		return Objects.equals(username, other.username);
	}

	@Override
	public String toString() {
		return "Usuarios [username=" + username + ", password=" + password + ", email=" + email + ", nombre=" + nombre
				+ ", apellidos=" + apellidos + ", direccion=" + direccion + ", enabled=" + enabled + ", fechaRegistro="
				+ fechaRegistro + ", perfiles=" + perfiles + "]";
	}
	

    
    // getters y setters...
}