package ADA_GLUCOSA_GIT;

import java.time.LocalDate;
import java.util.ArrayList;

public class Registro {
	private String Nombre;
	private ArrayList<Registro>Registros; 
	private LocalDate Fecha;
	private int Valor;
	
	public Registro (LocalDate Fecha, int Valor) {
		this.Fecha = Fecha;
		this.Valor = Valor;
	}
	
	public Registro (String Nombre) {
		this.Nombre = Nombre;
		this.Registros = new ArrayList<>();
	
	}
	
	public LocalDate getFecha() {
		return Fecha;
	}

	public void setFecha(LocalDate fecha) {
		Fecha = fecha;
	}

	public int getValor() {
		return Valor;
	}

	public void setValor(int valor) {
		Valor = valor;
	}
	
	public void AgregarRegistro (Registro Registro) {
		Registros.add(Registro);
	}
	
	public String getNombre() {
		return Nombre;
	}
	
	public void setNombre(String nombre) {
		Nombre = nombre;
	}
	
	public ArrayList<Registro> getRegistros() {
		return Registros;
	}
	
	public void setRegistros(ArrayList<Registro> registros) {
		Registros = registros;
	}
	
}


