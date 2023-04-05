package char_assaut;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.Area;
import java.awt.geom.RoundRectangle2D;

import outils.OutilsImage;

public class AmelioTank {
	private int x;
	private int y;
	private int largeur;
	private int hauteur;
	private TypeAmelioration typeAmelioration;
	private RoundRectangle2D.Double rectangle;
	private final int arc = 15;
	private Image image = null;
	private Area aireAmelio;

	public AmelioTank(int x, int y, int largeur, int hauteur, TypeAmelioration typeAmelioration, String image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.setTypeAmelioration(typeAmelioration);
		this.image = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
		creerLaGeometrie();
	}

	private void creerLaGeometrie() {
		rectangle = new RoundRectangle2D.Double(this.x, this.y, this.largeur, this.hauteur, this.arc, this.arc);
	}

	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		aireAmelio = new Area(rectangle);	
		g2dCopie.draw(rectangle);
		g2dCopie.drawImage(image, x, y, null);
	}

	public boolean estTouche(Area aireBoulet) {
		boolean estTouche=false;
		aireBoulet.intersect(aireAmelio);
		if (!aireBoulet.isEmpty()) {
			estTouche=true;
		}
		return estTouche;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getLargeur() {
		return largeur;
	}

	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}

	public int getHauteur() {
		return hauteur;
	}

	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}

	public Image getImage() {
		return image;
	}

	public void setImage(Image image) {
		this.image = image;
	}

	public TypeAmelioration getTypeAmelioration() {
		return typeAmelioration;
	}

	public void setTypeAmelioration(TypeAmelioration typeAmelioration) {
		this.typeAmelioration = typeAmelioration;
	}
	
}
