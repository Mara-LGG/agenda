package Implements;

import java.util.HashMap;

import Interfaces.Metodos;
import Models.Contactos;

public class Agenda implements Metodos{
	
	HashMap<Integer, Contactos> agenda = new HashMap<Integer, Contactos>();

	@Override
	public void registrar(Contactos contacto) {
		
		for(Contactos cont : agenda.values()) {
			
			if(cont.getNumero().equals(contacto.getNumero())) {
				System.out.println("Este número ya esta registrado");
				return;
			} // if
			
		} // for
		agenda.put(contacto.getId(), contacto);
		System.out.println("Contacto registrado");
	} // registrar

	@Override
	public Contactos buscarNum(String numero) {

	    for(Contactos cont : agenda.values()) {

	        if(cont.getNumero().equals(numero)) {
	            return cont;
	        } // if

	    } // for

	    return null;
	} // buscarNum

	@Override
	public Contactos buscarNombre(String nombre) {

	    for(Contactos cont : agenda.values()) {

	        if(cont.getNombre().equalsIgnoreCase(nombre)) {
	            return cont;
	        } // if

	    } // for

	    return null;
	} // buscarNombre

	@Override
	public void mostrar() {
		System.out.println(agenda);
		
	} // mostrar

	@Override
	public void eliminar(int id) {
		agenda.remove(id);
	} // eliminar

	@Override
	public int size() {
	
		return agenda.size();
	} // size

	@Override
	public void eliminarNombre(String nombre) {

	    for(Contactos cont : agenda.values()) {

	        if(cont.getNombre().equalsIgnoreCase(nombre)) {
	            agenda.remove(cont.getId());
	            return;
	        }  // if

	    } // for

	} // eliminarNombre

	@Override
	public Contactos editarNombre(String nombre , String nombreNuevo) {
		for(Contactos cont : agenda.values()) {
			if(cont.getNombre().equalsIgnoreCase(nombre)) {
				cont.setNombre(nombreNuevo);
				return cont;
			} // if
		} // for
		return null;
	} // editarNombre
	

} // class Agenda
