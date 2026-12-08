package Cu4tro;

import java.util.ArrayList;
import java.util.LinkedList;

public class Graff0 {

    int vertices;
    ArrayList<LinkedList<Integer>> adyacencia;

	public Graff0(int vertices) {

		this.vertices = vertices;
		this.adyacencia = new ArrayList<>();

		for (int i = 0; i < vertices; i++) {
			adyacencia.add(new LinkedList<>());
		}
		
	}


	public void agregarArista(int origen, int destino) {
		
		adyacencia.get(origen).add(destino);

	}

    public void mostrarGrafo() {

        for (int i = 0; i < vertices; i++) {
            System.out.print("Vertice " + i + ": ");
            for (Integer destino : adyacencia.get(i)) {
                System.out.print(destino + " ");
            }
            System.out.println();
        }

    }


    public static void main(String[] args) {
    
        Graff0 grafo = new Graff0(4);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(2, 4);
        grafo.agregarArista(3, 0);

        System.out.println("Grafo:");
        grafo.mostrarGrafo();
    }
    

}
