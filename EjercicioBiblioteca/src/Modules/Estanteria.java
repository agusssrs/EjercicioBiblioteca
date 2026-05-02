package Modules;

import java.util.Arrays;

public class Estanteria {
	private int codigo;
	private Libro[] libros;
	private int cantidadActual;
	
	public Estanteria (int codigo) {
		this.codigo = codigo;
		libros = new Libro[10];
		cantidadActual = 0;
	}
	
	public boolean agregarLibro(Libro libro) {
		boolean agregado = false;
		if (cantidadActual < libros.length && traerLibro(libro.getIsbn()) == null) {
			libros[cantidadActual] = libro;
			cantidadActual++;
			agregado = true;
		}
		return agregado;
	}
	
	public Libro traerLibro(String isbn) {
		Libro aux = null;
		int i = 0;
		
		while (i < cantidadActual && aux == null) {
			if(libros[i].getIsbn().equalsIgnoreCase(isbn)) {
				aux = libros [i];
			}
			i++;
		}
		
		return aux;
	}
	
	public int cantidadLibrosGrandes() {
		int cont = 0;
		
		for (int i = 0; i<cantidadActual; i++) {
			if(libros[i].getPaginas() > 300) {
				cont++;
			}
		}
		return cont;
	}

	@Override
	public String toString() {
		return "Estanteria [codigo=" + codigo + ", libros=" + Arrays.toString(libros) + ", cantidadActual="
				+ cantidadActual + "]";
	}
	
	
}
