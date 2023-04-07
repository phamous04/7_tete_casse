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
				new Edge(4, 5),
				new Edge(5, 0),
				new Edge(6, 5),
				new Edge(3, 6),
				new Edge(3, 2),
				new Edge(1, 0),
				new Edge(1, 2),
				new Edge(4, 3)
				);
		Graph graph = new Graph(listOfEdges, 7);
		graph.addResistance(5, 6, 10);
		graph.addResistance(0, 1, 20);
		graph.addVoltage(5,0, 6);
		graph.findAllPossibleCycles();
		graph.printCycles();
		graph.printListOfEdges();
		graph.findCyclesForAnalysis();
		graph.generateAdjacencyMatrixOfCycles();
		graph.printAdjacencyMatrixOfCycles();
		SMatrix equations = graph.generateKirchhofEquations();
		System.out.println("Courants");
		printArrayCurrents(equations.solvingLinearEquationsSystem());
	}

	public static void printArrayCurrents(double[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.println("I" + (i+1) + " = " + array[i]);
		}
	}
}
