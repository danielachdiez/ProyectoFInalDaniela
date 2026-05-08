package com.salesianostriana.dam;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Cita {

	private Long id;
	private String codigo;
	private LocalDateTime fecha;
	private String motivo;
	private double precioTotal;
	private EstadoCita estado;
	private Mascota mascota;
	private List<Observacion> observaciones = new ArrayList<>();

	public Cita() {
	}

	public Cita(Long id, String codigo, LocalDateTime fecha, String motivo) {
		this.id = id;
		this.codigo = codigo;
		this.fecha = fecha;
		this.motivo = motivo;
		this.estado = EstadoCita.PENDIENTE;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public double getPrecioTotal() {
		return precioTotal;
	}

	public void setPrecioTotal(double precioTotal) {
		this.precioTotal = precioTotal;
	}

	public EstadoCita getEstado() {
		return estado;
	}

	public void setEstado(EstadoCita estado) {
		this.estado = estado;
	}

	public Mascota getMascota() {
		return mascota;
	}

	public void setMascota(Mascota mascota) {
		if (this.mascota != null && this.mascota.getCitas().contains(this)) {
			this.mascota.getCitas().remove(this);
		}
		this.mascota = mascota;
		if (mascota != null && !mascota.getCitas().contains(this)) {
			mascota.getCitas().add(this);
		}
	}

	public List<Observacion> getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(List<Observacion> observaciones) {
		this.observaciones = observaciones;
	}

	public void addObservacion(Observacion obs) {
		if (!this.observaciones.contains(obs)) {
			this.observaciones.add(obs);
		}
		if (obs.getCita() != this) {
			obs.setCita(this);
		}
	}

	public void removeObservacion(Observacion obs) {
		this.observaciones.remove(obs);
		if (obs.getCita() == this) {
			obs.setCita(null);
		}
	}

}
