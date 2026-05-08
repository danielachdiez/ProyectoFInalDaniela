package com.salesianostriana.dam;

import java.util.ArrayList;
import java.util.List;

public class Mascota {

	private Long id;
	private String nombre;
	private String especie;
	private int edad;
	private List<Cliente> clientes = new ArrayList<>();
	private List<Cita> citas = new ArrayList<>();

	public Mascota() {
	}

	public Mascota(Long id, String nombre, String especie, int edad) {
		this.id = id;
		this.nombre = nombre;
		this.especie = especie;
		this.edad = edad;
	}

	// Getters y Setters completos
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

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public List<Cliente> getClientes() {
		return clientes;
	}

	public void setClientes(List<Cliente> clientes) {
		this.clientes = clientes;
	}

	public List<Cita> getCitas() {
		return citas;
	}

	public void setCitas(List<Cita> citas) {
		this.citas = citas;
	}

	public void addCita(Cita cita) {
		this.citas.add(cita);
		cita.setMascota(this);
	}

}
