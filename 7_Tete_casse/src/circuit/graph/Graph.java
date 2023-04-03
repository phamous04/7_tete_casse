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
	 *  Tous les cycles du graphe
	 */
	public static ArrayList<ArrayList<Integer>> cycles = new ArrayList<ArrayList<Integer>>();
	
	/**
	 * Méthode trouvant tous les cycles possibles à paritir d'une liste d'arrêts
	 * @param listOfEdges liste d'arrêts
	 * @return Tous les cycles possibles
	 */
	public static ArrayList<ArrayList<Integer>> findAllPossibleCycles(ArrayList<int[]> listOfEdges) {
		int start_node, node1,node2;
		int[] currentEdge;
		for (int i = 0; i< listOfEdges.size();i++) {
			ArrayList<Integer> path = new ArrayList<Integer>();
			start_node = listOfEdges.get(i)[0];
			node1 = start_node;
			node2 = listOfEdges.get(i)[1];
			path.add(node1);
			path.add(node2);
			
			explore(start_node, node1, node2, path, listOfEdges);
		}
		return null;
	}
	
	public static void explore(int start_node, int node1, int node2, ArrayList<Integer> path, ArrayList<int[]> listOfEdges) {
		ArrayList<Integer> pathCopy = new ArrayList<Integer>(path);
		ArrayList<int[]> paths = findAllPathsToMoveFromNode(node1, node2, pathCopy, listOfEdges);
		int numberOfPaths = paths.size();
		if (numberOfPaths == 0) {
			return;
		} else if (numberOfPaths == 1) {
			node1 = node2;
			node2 = paths.get(0)[1];
			if (node2 == start_node) {
				cycles.add(pathCopy);
			} else if ((!pathCopy.contains(node2))) {
				pathCopy.add(node2);
				explore(start_node, node1, node2, pathCopy, listOfEdges);
			}
		} else if (numberOfPaths > 1){
			for (int[] currentEdge : paths) {
				node1 = currentEdge[0];
				node2 = currentEdge[1];
				ArrayList<Integer> pathCopyCopy = new ArrayList<Integer>(pathCopy);
				if (node2 == start_node) {
					cycles.add(pathCopyCopy);
				}
				else if (!pathCopyCopy.contains(node2)) {
					pathCopyCopy.add(node2);
					explore(start_node, node1, node2, pathCopyCopy, listOfEdges);
				}
			}
		}
	}
	
	private static ArrayList<int[]> findAllPathsToMoveFromNode(int node1, int node2,  ArrayList<Integer> path, ArrayList<int[]> listOfEdges) {
		int[] currentEdge;
		ArrayList<int[]> paths_to_move = new ArrayList<int[]>();
		for (int i = 0; i<listOfEdges.size(); i++) {
			currentEdge = listOfEdges.get(i);
			if (!(node1 == path.get(path.size()-1))) {
				if ((currentEdge[0] == node2)) {
					paths_to_move.add(currentEdge);
				}
			}
		}
		return paths_to_move;
	}
	
	static void addEdgeToListOfEdge(ArrayList<int[]> listOfEdges, int i, int j) {
		int [] a = {i,j};
		listOfEdges.add(a);
	}
	
	static void printArrayListOfNormalArray(ArrayList<int[]> arrayList) {
		for (int i = 0; i<arrayList.size(); i++) {
			System.out.print("[");
			int[] currArray = arrayList.get(i);
			for (int j = 0; j<currArray.length; j++) {
				System.out.print(currArray[j]);
				if (j != currArray.length-1) {
					System.out.print(", ");
				}
			}
			System.out.print("], ");
		}
		System.out.println();
	}
}
