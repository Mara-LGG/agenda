package Interfaces;

import Models.Contactos;

public interface Metodos {

	public void registrar(Contactos contacto);
	
	public Contactos buscarNum(String numero);
	
	public Contactos buscarNombre(String nombre);
	
	public void mostrar();
	
	public void eliminar(int id);
	
	public int size();
	
	public void eliminarNombre(String nombre);
	
	public Contactos editarNombre(String nombre, String nombreNuevo);
	

	
} // interface Metodos
