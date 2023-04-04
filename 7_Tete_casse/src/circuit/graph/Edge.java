package circuit.graph;
/**
 * Classe représentant une arrête (edge) d'un graphe.
 * @author  Ismaïl Boukari
 */
public class Edge {

    /**
     * Sommet d'origine
     */
    private int origine; 
    /**
     * Sommet de destination
     */
    private int destination;

    /**
     * Constructeur créant une nouvelle arrête.
     * @param origine origine
     * @param destination destination
     */
    public Edge(int origine, int destination) {
        this.origine = origine;
        this.destination = destination;
    }

    /**
     * Retourne le sommet d'origine.
     * @return origine
     */
	public int getOrigine() {
		return origine;
	}

    /**
     * Retourne le sommet de destination.
     * @return destination
     */
	public int getDestination() {
		return destination;
	}

    /**
     * Modifie le sommet d'origine.
     * @param origine origine
     */
	public void setOrigine(int origine) {
		this.origine = origine;
	}

    /**
     * Modifie le sommet de destination.
     * @param destination destination
     */
	public void setDestination(int destination) {
		this.destination = destination;
	}
    
}
