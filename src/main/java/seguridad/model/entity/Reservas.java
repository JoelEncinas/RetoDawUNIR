package seguridad.model.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "reservas")
public class Reservas implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_reserva")
	private Integer idReserva;
	
	@ManyToOne
	@JoinColumn(name = "id_evento")
	private Eventos evento;
	
	@ManyToOne
	@JoinColumn(name = "username")
	private Usuarios usuario;
	
	
	private double precioVenta;
	private String observaciones;
	private int cantidad;
	
	public Reservas() {
		super();
	}

	public Reservas(Integer idReserva, Eventos eventos, Usuarios usuarios, double precioVenta,
			String observaciones, int cantidad) {
		super();
		this.idReserva = idReserva;
		this.evento = eventos;
		this.usuario = usuarios;
		this.precioVenta = precioVenta;
		this.observaciones = observaciones;
		this.cantidad = cantidad;
	}

	public Integer getIdReserva() {
		return idReserva;
	}

	public void setIdReserva(Integer idReserva) {
		this.idReserva = idReserva;
	}

	public Eventos getEventos() {
		return evento;
	}

	public void setEventos(Eventos eventos) {
		this.evento = eventos;
	}

	public Usuarios getUsuarios() {
		return usuario;
	}

	public void setUsuarios(Usuarios usuarios) {
		this.usuario = usuarios;
	}

	

	public double getPrecioVenta() {
		return precioVenta;
	}

	public void setPrecioVenta(double precioVenta) {
		this.precioVenta = precioVenta;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idReserva);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Reservas))
			return false;
		Reservas other = (Reservas) obj;
		return idReserva == other.idReserva;
	}

	@Override
	public String toString() {
		return "Reservas [idReserva=" + idReserva + ", eventos=" + evento + ", usuarios=" + usuario +
				", precioVenta=" + precioVenta + ", observaciones=" + observaciones + ", cantidad="
				+ cantidad + "]";
	}
	
	
	
	

}
