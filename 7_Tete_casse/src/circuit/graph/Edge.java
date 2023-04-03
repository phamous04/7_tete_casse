package circuit.graph;
/**
 * Classe représentant une arrête (edge) d'un graphe.
 * @author  Ismaïl Boukari
 */
public class Edge {

    /**
     * Sommet d'origine
     */
    int origine; 
    /**
     * Sommet de destination
     */
    int destination;

    /**
     * Constructeur créant une nouvelle arrête.
     * @param origine
     * @param destination
     */
    public Edge(int origine, int destination) {
        this.origine = origine;
        this.destination = destination;
    }
    
}
