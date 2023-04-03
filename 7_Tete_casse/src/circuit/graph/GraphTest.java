package circuit.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GraphTest {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Edge> listOfEdges = Arrays.asList(
				new Edge(1, 2),
				new Edge(2, 4),
				new Edge(4, 1),
				new Edge(4, 6),
				new Edge(2, 5),
				new Edge(5, 1),
				new Edge(4, 3),
				new Edge(3, 8),
				new Edge(8, 7),
				new Edge(7, 4)
				);
		Graph graph = new Graph(listOfEdges);
		graph.printListOfEdges();		
		// DDD
	}
}
