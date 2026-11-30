package Models;

public class Contactos {
	
	private int id;
	private String nombre;
	private String apellido;
	private String numero;
	
	private static int incrementoId = 0;

	public Contactos(String nombre, String apellido, String numero) {
		this.id = ++ incrementoId;
		this.nombre = nombre;
		this.apellido = apellido;
		this.numero = numero;
		this.incrementoId = incrementoId;
	} // constructor

	
	//getters  and setters
	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}


	@Override
	public String toString() {
		return "Contactos [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido + ", numero=" + numero + "]";
	} // toString
	

} // class Contactos
