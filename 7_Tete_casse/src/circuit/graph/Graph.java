package circuit.graph;

import java.util.ArrayList;

import circuit.Node;

/**
 * Classe représentant l'implémentation de la théorie des graphes.
 * @author Ismaïl Boukari
 *
 */
public class Graph {

	/**
	 * Nombre de sommets (noeuds)
	 */
	private int V;
	/**
	 * Liste d'ajacence
	 */
	private ArrayList<ArrayList<Integer>> adjacencyList;
	/**
	 * Matrice d'ajacence
	 */
	private int[][] adjacencyMatrix;

	/**
	 * Contructeur créant une nouveau graphe.
	 * 
	 * @param V Nombre de sommets (noeuds)
	 */
	public Graph(int V) {

		this.V = V;

		for (int i = 0; i < this.V; i++) {
			adjacencyList.add(new ArrayList<Integer>());
		}

		adjacencyMatrix = new int[this.V][this.V];

	}
	
	/**
	 * Méthode ajoutant une connection entre deux sommets (noeuds).
	 * @param node1 Noeud d'origine
	 * @param node2 Noeud connecté au noeud d'origine
	 */
	public void addConnection(int node1, int node2) {
		adjacencyList.get(node1).add(node2);
		adjacencyMatrix[node1][node2] = 1;
	}
	
	/**
	 * Méthode générant une liste d'arrêts
	 * @return La liste d'arrêts
	 */
	public ArrayList<int[]> generateListOfEdges(){
		ArrayList<int[]> listOfEdges = new ArrayList<int[]>();
		for(int origine = 0; origine<this.V; origine++) {
			ArrayList<Integer> connectionsOfNode = adjacencyList.get(origine);
			for (int destination = 0; destination<connectionsOfNode.size(); destination++) {
				if (origine < destination) {
					int [] a = {origine,destination};
					listOfEdges.add(a);
				}
			}
		}
		return listOfEdges;
	}
	
	/**
	 * Méthode trouvant tous les cycles possibles à paritir d'une liste d'arrêts
	 * @param listOfEdges liste d'arrêts
	 * @return Tous les cycles possibles
	 */
	public static ArrayList<ArrayList<Integer>> findAllPossibleCycles(ArrayList<int[]> listOfEdges) {
		int start_node, node1,node2;
		int[] currentEdge;
		boolean foundEdge = false;
		ArrayList<ArrayList<Integer>> cycles = new ArrayList<ArrayList<Integer>>();
		for (int i = 0; i < listOfEdges.size(); i++) {
		
			ArrayList<Integer> path = new ArrayList<Integer>();
			currentEdge = listOfEdges.get(i);
			start_node = currentEdge[0];
			node1 = start_node;
			node2 = currentEdge[1];
			path.add(0, node1);
			path.add(1, node2);
			
			//pas fini
			
		}
		
		return null;
	}
	
	
}
