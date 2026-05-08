package com.salesianostriana.dam;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

	private Long id;
	private String nombre;
	private String email;
	private String telefono;
	private List<Mascota> mascotas = new ArrayList<>();

	public Cliente() {
	}

	public Cliente(Long id, String nombre, String email, String telefono) {
		this.id = id;
		this.nombre = nombre;
		this.email = email;
		this.telefono = telefono;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public List<Mascota> getMascotas() {
		return mascotas;
	}

	public void setMascotas(List<Mascota> mascotas) {
		this.mascotas = mascotas;
	}

	public void addMascota(Mascota mascota) {
		if (!this.mascotas.contains(mascota)) {
			this.mascotas.add(mascota);
		}
		if (!mascota.getClientes().contains(this)) {
			mascota.getClientes().add(this);
		}
	}

	public void removeMascota(Mascota mascota) {
		this.mascotas.remove(mascota);
		mascota.getClientes().remove(this);
	}
}
