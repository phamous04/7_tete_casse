package video;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

/**
 * Classe Main qui étend la classe Application de JavaFX pour lancer
 * l'application.
 * 
 * @author Tin Pham
 *
 */
public class Main extends Application {

	/**
	 * Méthode start() qui initialise la fenêtre principale de l'application.
	 * 
	 * @param primaryStage La scène principale de l'application.
	 */
	@Override
	public void start(Stage primaryStage) {
		try {

			// Charge la scène depuis le fichier Scene.fxml
			Parent root = FXMLLoader.load(getClass().getResource("Scene.fxml"));

			// Crée une nouvelle scène avec la racine précédemment chargée
			Scene scene = new Scene(root);

			// Ajoute la feuille de style de l'application à la scène
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

			// Définit la scène principale de l'application
			primaryStage.setScene(scene);

			// Affiche la fenêtre principale de l'application
			primaryStage.show();

		} catch (Exception e) {
			// Affiche la trace de l'exception en cas d'erreur
			e.printStackTrace();
		}
	}

	/**
	 * Méthode main() qui lance l'application.
	 * 
	 * @param args Les arguments de la ligne de commande.
	 */
	public static void main(String[] args) {
		launch(args);
	}
}
