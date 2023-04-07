package circuit.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import circuit.kirchhof.SMatrix;

/**
 * Classe testant les implémentations de la classe Graph.
 * @author Ismaïl Boukari
 */
public class GraphTest {
	/**
	 * Méthode principale.
	 * @param args Arguments de la ligne de commande.
	 */
	public static void main(String[] args) {
		List<Edge> listOfEdges = Arrays.asList(
				new Edge(1-1, 2-1),
				new Edge(2-1, 4-1),
				new Edge(4-1, 1-1),
				new Edge(4-1, 6-1),
				new Edge(2-1, 5-1),
				new Edge(5-1, 1-1),
				new Edge(4-1, 3-1),
				new Edge(3-1, 8-1),
				new Edge(8-1, 7-1),
				new Edge(7-1, 4-1)
				);
		Graph graph = new Graph(listOfEdges, 8);
		graph.findAllPossibleCycles();
		graph.printCycles();
		graph.printListOfEdges();
		graph.generateAdjacencyMatrixOfCycles();
		graph.printAdjacencyMatrixOfCycles();
		SMatrix equations = graph.generateKirchhofEquations();
	}
}
