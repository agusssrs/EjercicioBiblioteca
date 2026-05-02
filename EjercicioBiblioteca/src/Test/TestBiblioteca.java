package Test;

import Modules.Estanteria;
import Modules.Libro;

public class TestBiblioteca {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Estanteria estanteria = new Estanteria(1);
		
		estanteria.agregarLibro(new Libro("111", "El extraño caso del Dr. Jekyll y Mr. Hyde", "Robert Louis Stevenson", 80));
		estanteria.agregarLibro(new Libro("222", "El diario de Anna Frank", "Anna Frank", 150));
		estanteria.agregarLibro(new Libro("333", "Habitos atomicos", "James Clear", 330));
		
		System.out.println(estanteria);
		
		System.out.println("Busqueda: ");
		System.out.println(estanteria.traerLibro("111"));
		
		System.out.println("Cantidad de libros con mas de 300 paginas: " + estanteria.cantidadLibrosGrandes());
	}

}
