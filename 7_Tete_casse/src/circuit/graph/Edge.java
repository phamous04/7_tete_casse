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

    /**
     * Retourne le sommet d'origine.
     * @return
     */
	public int getOrigine() {
		return origine;
	}

    /**
     * Retourne le sommet de destination.
     * @return
     */
	public int getDestination() {
		return destination;
	}

    /**
     * Modifie le sommet d'origine.
     * @param origine
     */
	public void setOrigine(int origine) {
		this.origine = origine;
	}

    /**
     * Modifie le sommet de destination.
     * @param destination
     */
	public void setDestination(int destination) {
		this.destination = destination;
	}
    
}
