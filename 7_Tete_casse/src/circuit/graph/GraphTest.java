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
				new Edge(1, 0),
				new Edge(1, 2),
				new Edge(2, 3),
				new Edge(3, 4),
				new Edge(4, 5),
				new Edge(5, 6),
				new Edge(6, 7),
				new Edge(7, 0),
				new Edge(3, 8),
				new Edge(8, 9),
				new Edge(9, 10),
				new Edge(10, 11),
				new Edge(11, 0)
				);
		Graph graph = new Graph(listOfEdges, 12);
		graph.addResistance(6, 5, 5);
		graph.addResistance(9, 10, 2);
		graph.addVoltage(1,2, 10);
		graph.findAllPossibleCycles();
		graph.printCycles();
		graph.printListOfEdges();
		graph.findCyclesForAnalysis();
		graph.generateAdjacencyMatrixOfCycles();
		graph.printAdjacencyMatrixOfCycles();
		SMatrix equations = graph.generateKirchhofEquations();
		System.out.println("Courants");
		printArrayCurrents(equations.solvingLinearEquationsSystem());
		graph.generateCurrentMatrix();
		graph.printCurrentMatrix();
	}

	public static void printArrayCurrents(double[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.println("I" + (i+1) + " = " + array[i]);
		}
	}
}
