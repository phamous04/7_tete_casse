package circuit.graph;

import java.util.ArrayList;

public class GraphTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<int[]> listOfEdges = new ArrayList<int[]>();
		Graph.addEdgeToListOfEdge(listOfEdges, 1, 2);
		Graph.addEdgeToListOfEdge(listOfEdges, 2, 4);
		Graph.addEdgeToListOfEdge(listOfEdges, 4, 1);
		Graph.addEdgeToListOfEdge(listOfEdges, 4, 6);
		Graph.addEdgeToListOfEdge(listOfEdges, 2, 5);
		Graph.addEdgeToListOfEdge(listOfEdges, 5, 1);
		Graph.addEdgeToListOfEdge(listOfEdges, 4, 3);
		Graph.addEdgeToListOfEdge(listOfEdges, 3, 8);
		Graph.addEdgeToListOfEdge(listOfEdges, 8, 7);
		Graph.addEdgeToListOfEdge(listOfEdges, 7, 4);
		Graph.findAllPossibleCycles(listOfEdges);
		ArrayList<ArrayList<Integer>> cycles = Graph.cycles;
		// [[1,2], [2,4], [4,1], [4,6], [2,5], [5,1], [4,3], [3,8], [8,7], [7,4]]
		System.out.println(cycles.get(0).get(2));
	}

}
