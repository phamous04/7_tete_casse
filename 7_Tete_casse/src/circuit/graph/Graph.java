package circuit.graph;

import java.util.ArrayList;
import java.util.List;
import circuit.Node;

/**
 * Classe représentant l'implémentation de la théorie des graphes.
 * 
 * @author Ismaïl Boukari
 *
 */
public class Graph {
	/**
	 * Tous les cycles du graphe
	 */
	public ArrayList<ArrayList<Integer>> cycles = new ArrayList<ArrayList<Integer>>();
	public List<Edge> edges = new ArrayList<Edge>();
	/**
	 * Nombre de sommets (noeuds)
	 */
	private int V;
	/**
	 * Liste d'ajacence
	 */
	private List<ArrayList<Integer>> adjacencyList;
	/**
	 * Matrice d'ajacence
	 */
	private int[][] adjacencyMatrix;

	/**
	 * Contructeur créant une nouveau graphe.
	 * 
	 * @param V Nombre de sommets (noeuds)
	 */
	public Graph(int[][] adjacencyMatrix) {
		this.V = adjacencyMatrix.length;
		this.adjacencyMatrix = adjacencyMatrix;
		adjacencyList = new ArrayList<ArrayList<Integer>>();
		for (int i = 0; i < this.V; i++) {
			adjacencyList.add(new ArrayList<Integer>());
		}
		for (int i = 0; i < this.V; i++) {
			for (int j = 0; j < this.V; j++) {
				if (adjacencyMatrix[i][j] == 1) {
					adjacencyList.get(i).add(j);
				}
			}
		}
		for (int i = 0; i < adjacencyList.size(); i++) {
			for (int j = 0; j < adjacencyList.get(i).size(); j++) {
				Edge edge = new Edge(i, adjacencyList.get(i).get(j));
				Edge edge2 = new Edge(adjacencyList.get(i).get(j), i);
				if (!edges.contains(edge) && !edges.contains(edge2)) {
					edges.add(edge);
				}
			}
		}
	}

	/**
	 * Contructeur créant une nouveau graphe à partir d'une liste d'arrêts.
	 * 
	 * @param edges Liste d'arrêts
	 */
	public Graph(List<Edge> edges) {
		this.edges = edges;
		this.V = edges.size() + 1;

		adjacencyMatrix = new int[this.V][this.V];
		adjacencyList = new ArrayList<ArrayList<Integer>>();

		for (int i = 0; i < this.V; i++) {
			adjacencyList.add(new ArrayList<Integer>());
		}

		for (Edge edge : edges) {
			adjacencyList.get(edge.origine).add(edge.destination);
			adjacencyMatrix[edge.origine][edge.destination] = 1;
		}
	}

	/**
	 * Méthode ajoutant une connection entre deux sommets (noeuds).
	 * 
	 * @param node1 Noeud d'origine
	 * @param node2 Noeud connecté au noeud d'origine
	 */
	public void addConnection(int node1, int node2) {
		adjacencyList.get(node1).add(node2);
		adjacencyMatrix[node1][node2] = 1;
	}

	/**
	 * Méthode générant une liste d'arrêts.
	 * 
	 * @return La liste d'arrêts
	 */
	public ArrayList<int[]> generateListOfEdges() {
		ArrayList<int[]> listOfEdges = new ArrayList<int[]>();
		for (int origine = 0; origine < this.V; origine++) {
			ArrayList<Integer> connectionsOfNode = adjacencyList.get(origine);
			for (int destination = 0; destination < connectionsOfNode.size(); destination++) {
				if (origine < destination) {
					int[] a = { origine, destination };
					listOfEdges.add(a);
				}
			}
		}
		return listOfEdges;
	}

	/**
	 * Méthode trouvant tous les cycles possibles à paritir d'une liste d'arrêts.
	 * 
	 * @param listOfEdges liste d'arrêts
	 * @return Tous les cycles possibles
	 */
	public void findAllPossibleCycles() {
		int start_node, node1, node2;
		for (int i = 0; i < edges.size(); i++) {
			ArrayList<Integer> path = new ArrayList<Integer>();
			start_node = edges.get(i).getOrigine();
			node1 = start_node;
			node2 = edges.get(i).getDestination();
			path.add(node1);
			path.add(node2);

			explore(start_node, node1, node2, path);
		}
	}

	/**
	 * Méthode trouvant tous les chemins possibles à partir d'un noeud.
	 * 
	 * @param start_node  Noeud de départ
	 * @param node1       Noeud d'origine
	 * @param node2       Noeud connecté au noeud d'origine
	 * @param path        Chemin actuel
	 * @param listOfEdges Liste d'arrêts
	 */
	public void explore(int start_node, int node1, int node2, ArrayList<Integer> path) {
		ArrayList<Edge> paths = findAllPathsToMoveFromNode(node1, node2, path);
		int numberOfPaths = paths.size();
		if (numberOfPaths == 0) {
			return;
		} else if (numberOfPaths == 1) {
			node1 = node2;
			node2 = paths.get(0).destination;
			if (node2 == start_node) {
				path.sort(null);
				if (!cycles.contains(path))
					cycles.add(path);

			} else if ((!path.contains(node2))) {
				path.add(node2);
				explore(start_node, node1, node2, path);
			}
		} else if (numberOfPaths > 1) {
			for (Edge currentEdge : paths) {
				node1 = currentEdge.getOrigine();
				node2 = currentEdge.destination;
				ArrayList<Integer> pathCopy = new ArrayList<Integer>(path);
				if (node2 == start_node) {
					pathCopy.sort(null);
					if (!cycles.contains(pathCopy))
						cycles.add(pathCopy);
				} else if (!pathCopy.contains(node2)) {
					pathCopy.add(node2);
					explore(start_node, node1, node2, pathCopy);
				}
			}
		}
	}

	/**
	 * Méthode trouvant tous les chemins possibles à partir d'un noeud.
	 * 
	 * @param node1 Noeud d'origine
	 * @param node2 Noeud connecté au noeud d'origine
	 * @param path  Chemin actuel
	 * @return
	 */
	private ArrayList<Edge> findAllPathsToMoveFromNode(int node1, int node2, ArrayList<Integer> path) {
		Edge currentEdge;
		ArrayList<Edge> paths_to_move = new ArrayList<Edge>();
		for (int i = 0; i < edges.size(); i++) {
			currentEdge = edges.get(i);
			if (!(node1 == path.get(path.size() - 1))) { // pas sur si cette condition change qqch.
				if ((currentEdge.getOrigine() == node2)) {
					paths_to_move.add(currentEdge);
				}
			}
		}
		return paths_to_move;
	}

	/**
	 * Méthode affichant la une liste de tableaux d'entiers.
	 * 
	 * @param arrayList La liste de tableaux d'entiers
	 */
	private void printArrayListOfNormalArray(ArrayList<int[]> arrayList) {
		for (int i = 0; i < arrayList.size(); i++) {
			System.out.print("[");
			int[] currArray = arrayList.get(i);
			for (int j = 0; j < currArray.length; j++) {
				System.out.print(currArray[j]);
				if (j != currArray.length - 1) {
					System.out.print(", ");
				}
			}
			if (i != arrayList.size() - 1) {
				System.out.print("], ");
			}
		}
		System.out.println();
	}

	/**
	 * Méthode affichant la une liste de listes d'entiers.
	 * 
	 * @param arrayList La liste de listes d'entiers
	 */
	private void printArrayListOfArrayList(ArrayList<ArrayList<Integer>> arrayList) {
		System.out.print("[");
		for (int i = 0; i < arrayList.size(); i++) {
			System.out.print("[");
			ArrayList<Integer> currArray = arrayList.get(i);
			for (int j = 0; j < currArray.size(); j++) {
				System.out.print(currArray.get(j));
				if (j != currArray.size() - 1) {
					System.out.print(", ");
				}
			}
			if (i != arrayList.size() - 1) {
				System.out.print("], ");
			} else {
				System.out.print("]");
			}
		}
		System.out.print("]");
		System.out.println();
	}

	/**
	 * Méthode affichant les cycles du graphe trouvés.
	 */
	public void printCycles() {
		System.out.print("Cycles : ");
		printArrayListOfArrayList(cycles);
	}

	/**
	 * Méthode affichant la liste d'arrêts du graphe.
	 */
	public void printListOfEdges() {
		System.out.print("Liste d'arrêts : ");
		for (Edge edge : edges) {
			System.out.print("[" + edge.origine + ", " + edge.destination + "],");
		}
	}

}
