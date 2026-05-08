package com.salesianostriana.dam;

import java.time.LocalDateTime;

public class Observacion {

	private Long id;
	private String texto;
	private LocalDateTime fechaCreacion;
	private Cita cita;

	public Observacion() {
		this.fechaCreacion = LocalDateTime.now();
	}

	public Observacion(Long id, String texto) {
		this.id = id;
		this.texto = texto;
		this.fechaCreacion = LocalDateTime.now();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Cita getCita() {
		return cita;
	}

	public void setCita(Cita cita) {
		if (this.cita != null && this.cita.getObservaciones().contains(this)) {
			this.cita.getObservaciones().remove(this);
		}
		this.cita = cita;
		if (cita != null && !cita.getObservaciones().contains(this)) {
			cita.getObservaciones().add(this);
		}
	}

}
